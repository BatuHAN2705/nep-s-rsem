package com.example.data

import android.content.Context
import coil.ImageLoader
import coil.disk.DiskCache
import coil.memory.MemoryCache
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.net.URLEncoder
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit

object RecipeImageResolver {

  private const val PREFS_NAME = "recipe_image_url_cache_v3"
  private const val USER_AGENT = "NePisirsemAndroid/1.0 (TurkishRecipeAssistant; contact@nepisirsem.app)"

  private val memoryUrlCache = ConcurrentHashMap<String, String>()
  private val assignedUrls = ConcurrentHashMap.newKeySet<String>()
  private val resolutionMutex = Mutex()
  private var prefsLoaded = false

  @Volatile
  private var sharedImageLoader: ImageLoader? = null

  private val okHttpClient: OkHttpClient by lazy {
    val dispatcher = Dispatcher().apply {
      maxRequests = 16
      maxRequestsPerHost = 5
    }
    OkHttpClient.Builder()
      .dispatcher(dispatcher)
      .retryOnConnectionFailure(true)
      .connectTimeout(12, TimeUnit.SECONDS)
      .readTimeout(15, TimeUnit.SECONDS)
      .addInterceptor { chain ->
        val req = chain.request().newBuilder()
          .header("User-Agent", USER_AGENT)
          .header("Accept", "image/webp,image/jpeg,image/png,*/*;q=0.8")
          .build()
        var response = chain.proceed(req)
        if ((response.code == 429 || response.code == 503) && !response.isSuccessful) {
          response.close()
          try {
            Thread.sleep(600L)
          } catch (_: InterruptedException) {
          }
          response = chain.proceed(req)
        }
        response
      }
      .build()
  }

  fun getImageLoader(context: Context): ImageLoader {
    return sharedImageLoader ?: synchronized(this) {
      sharedImageLoader ?: ImageLoader.Builder(context.applicationContext)
        .okHttpClient(okHttpClient)
        .memoryCache {
          MemoryCache.Builder(context.applicationContext)
            .maxSizePercent(0.25)
            .build()
        }
        .diskCache {
          DiskCache.Builder()
            .directory(context.applicationContext.cacheDir.resolve("dish_image_cache"))
            .maxSizeBytes(80L * 1024L * 1024L)
            .build()
        }
        .crossfade(true)
        .build()
        .also { sharedImageLoader = it }
    }
  }

  private fun ensurePrefsLoaded(context: Context) {
    if (prefsLoaded) return
    synchronized(this) {
      if (prefsLoaded) return
      val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
      for ((key, value) in prefs.all) {
        val url = value as? String
        if (!url.isNullOrBlank()) {
          memoryUrlCache[key] = url
          assignedUrls.add(url)
        }
      }
      prefsLoaded = true
    }
  }

  fun getCachedUrl(context: Context, recipeId: String): String? {
    VerifiedRecipeImages.urls[recipeId]?.takeIf { it.isNotBlank() }?.let { return it }
    ensurePrefsLoaded(context)
    return memoryUrlCache[recipeId]
  }

  suspend fun resolveImageUrl(context: Context, recipe: Recipe): String? {
    if (recipe.imageUrl.isNotBlank()) return recipe.imageUrl
    VerifiedRecipeImages.urls[recipe.id]?.takeIf { it.isNotBlank() }?.let { return it }

    ensurePrefsLoaded(context)
    memoryUrlCache[recipe.id]?.let { return it }

    return withContext(Dispatchers.IO) {
      memoryUrlCache[recipe.id]?.let { return@withContext it }

      val resolved = findDistinctImageUrl(recipe)
      if (!resolved.isNullOrBlank()) {
        resolutionMutex.withLock {
          memoryUrlCache[recipe.id] = resolved
          assignedUrls.add(resolved)
          context.applicationContext
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(recipe.id, resolved)
            .apply()
        }
      }
      resolved
    }
  }

  private fun findDistinctImageUrl(recipe: Recipe): String? {
    val candidates = mutableListOf<String>()

    // 1. Try Turkish Wikipedia article pageimage
    if (recipe.wikiTitle.isNotBlank()) {
      fetchWikipediaThumbnail("https://tr.wikipedia.org/w/api.php", recipe.wikiTitle)?.let {
        if (isValidFoodImageUrl(it)) candidates.add(it)
      }
    }

    // 2. Try English Wikipedia article pageimage
    if (recipe.enWikiTitle.isNotBlank()) {
      fetchWikipediaThumbnail("https://en.wikipedia.org/w/api.php", recipe.enWikiTitle)?.let {
        if (isValidFoodImageUrl(it)) candidates.add(it)
      }
    }

    // 3. Pick first unused candidate from Wikipedia
    candidates.firstOrNull { !assignedUrls.contains(it) }?.let { return it }

    // 4. Search Wikimedia Commons for distinct photo of this exact dish
    val searchTerms = listOfNotNull(
      recipe.imageSearchQuery.takeIf { it.isNotBlank() },
      recipe.title,
      "${recipe.title} yemek"
    ).distinct()

    for (query in searchTerms) {
      val commonsResults = searchWikimediaCommonsImages(query)
      val uniqueMatch = commonsResults.firstOrNull { !assignedUrls.contains(it) }
      if (uniqueMatch != null) return uniqueMatch
      if (candidates.isEmpty() && commonsResults.isNotEmpty()) {
        candidates.addAll(commonsResults)
      }
    }

    return candidates.firstOrNull()
  }

  private fun fetchWikipediaThumbnail(endpoint: String, title: String): String? {
    return try {
      val encodedTitle = URLEncoder.encode(title, "UTF-8")
      val url = "$endpoint?action=query&titles=$encodedTitle&prop=pageimages&pithumbsize=640&redirects=1&format=json"
      val body = executeGet(url) ?: return null
      val pages = JSONObject(body).optJSONObject("query")?.optJSONObject("pages") ?: return null
      val keys = pages.keys()
      while (keys.hasNext()) {
        val page = pages.optJSONObject(keys.next()) ?: continue
        val thumb = page.optJSONObject("thumbnail")?.optString("source")
        if (!thumb.isNullOrBlank() && isValidFoodImageUrl(thumb)) {
          return thumb
        }
      }
      null
    } catch (_: Exception) {
      null
    }
  }

  private fun searchWikimediaCommonsImages(query: String): List<String> {
    return try {
      val encodedQuery = URLEncoder.encode(query, "UTF-8")
      val url = "https://commons.wikimedia.org/w/api.php?action=query&generator=search&gsrnamespace=6&gsrlimit=8&gsrsearch=$encodedQuery&prop=imageinfo&iiprop=url|mime|size&iiurlwidth=640&format=json"
      val body = executeGet(url) ?: return emptyList()
      val pages = JSONObject(body).optJSONObject("query")?.optJSONObject("pages") ?: return emptyList()

      val ranked = mutableListOf<Pair<Int, String>>()
      val keys = pages.keys()
      while (keys.hasNext()) {
        val page = pages.optJSONObject(keys.next()) ?: continue
        val index = page.optInt("index", 99)
        val imageInfoArray = page.optJSONArray("imageinfo") ?: continue
        if (imageInfoArray.length() == 0) continue
        val info = imageInfoArray.optJSONObject(0) ?: continue
        val mime = info.optString("mime", "")
        val width = info.optInt("width", 0)
        val thumbUrl = info.optString("thumburl").ifBlank { info.optString("url") }

        val isPhotoMime = mime == "image/jpeg" || mime == "image/png" || mime == "image/webp"
        if (isPhotoMime && width >= 250 && isValidFoodImageUrl(thumbUrl)) {
          ranked.add(index to thumbUrl)
        }
      }

      ranked.sortedBy { it.first }.map { it.second }
    } catch (_: Exception) {
      emptyList()
    }
  }

  private fun executeGet(url: String): String? {
    val request = Request.Builder()
      .url(url)
      .get()
      .build()
    okHttpClient.newCall(request).execute().use { response ->
      if (!response.isSuccessful) return null
      return response.body?.string()
    }
  }

  private fun isValidFoodImageUrl(url: String): Boolean {
    val lower = url.lowercase()
    if (!lower.startsWith("http")) return false
    val blockedSubstrings = listOf(
      ".svg", ".pdf", ".ogg", ".ogv", ".webm", ".tif",
      "flag_of_", "coat_of_arms", "map_of_", "location_map",
      "commons-logo", "wiki-logo", "ambox", "crystal_clear", "icon"
    )
    return blockedSubstrings.none { lower.contains(it) }
  }
}
