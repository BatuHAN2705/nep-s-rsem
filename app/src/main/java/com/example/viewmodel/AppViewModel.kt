package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.data.Ingredient
import com.example.data.IngredientCategory
import com.example.data.Recipe
import com.example.data.RecipeIngredient
import com.example.data.RecipeMatch
import com.example.data.SampleData
import com.example.data.ScreenTab
import com.example.data.UserSettings
import com.example.data.WeeklyDayPlan
import com.example.data.WeeklyNeededItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.data.KitchenTip
import com.example.data.KitchenTipsData
import java.util.Calendar
import java.util.UUID

class AppViewModel : ViewModel() {

  // Navigation
  private val _activeTab = MutableStateFlow(ScreenTab.PANTRY)
  val activeTab: StateFlow<ScreenTab> = _activeTab.asStateFlow()

  private val _isWelcomeDismissed = MutableStateFlow(false)
  val isWelcomeDismissed: StateFlow<Boolean> = _isWelcomeDismissed.asStateFlow()

  private val _selectedRecipeForDetail = MutableStateFlow<Recipe?>(null)
  val selectedRecipeForDetail: StateFlow<Recipe?> = _selectedRecipeForDetail.asStateFlow()

  // Dynamic Ingredients List (Predefined + User added custom ingredients)
  private val _customIngredients = MutableStateFlow<List<Ingredient>>(emptyList())
  val customIngredients: StateFlow<List<Ingredient>> = _customIngredients.asStateFlow()

  // Selected / In-Fridge Ingredients: Starts at 0 (emptySet)
  private val _selectedIngredientIds = MutableStateFlow<Set<String>>(emptySet())
  val selectedIngredientIds: StateFlow<Set<String>> = _selectedIngredientIds.asStateFlow()

  private val _pantrySearchQuery = MutableStateFlow("")
  val pantrySearchQuery: StateFlow<String> = _pantrySearchQuery.asStateFlow()

  private val _selectedPantryCategory = MutableStateFlow<IngredientCategory?>(null)
  val selectedPantryCategory: StateFlow<IngredientCategory?> = _selectedPantryCategory.asStateFlow()

  // Recipe Filter State
  private val _recipeSearchQuery = MutableStateFlow("")
  val recipeSearchQuery: StateFlow<String> = _recipeSearchQuery.asStateFlow()

  private val _filterMaxTimeMinutes = MutableStateFlow<Int?>(null)
  val filterMaxTimeMinutes: StateFlow<Int?> = _filterMaxTimeMinutes.asStateFlow()

  private val _filterDifficulty = MutableStateFlow<String?>(null)
  val filterDifficulty: StateFlow<String?> = _filterDifficulty.asStateFlow()

  private val _filterTag = MutableStateFlow<String?>(null)
  val filterTag: StateFlow<String?> = _filterTag.asStateFlow()

  private val _filterOnlyFullMatch = MutableStateFlow(false)
  val filterOnlyFullMatch: StateFlow<Boolean> = _filterOnlyFullMatch.asStateFlow()

  // Favorites: Starts at 0 (emptySet) - User manually adds via heart button
  private val _favoriteRecipeIds = MutableStateFlow<Set<String>>(emptySet())
  val favoriteRecipeIds: StateFlow<Set<String>> = _favoriteRecipeIds.asStateFlow()

  private val _userSettings = MutableStateFlow(UserSettings())
  val userSettings: StateFlow<UserSettings> = _userSettings.asStateFlow()

  // Weekly Planner
  private val _weeklyPlan = MutableStateFlow(SampleData.initialWeeklyPlan)
  val weeklyPlan: StateFlow<List<WeeklyDayPlan>> = _weeklyPlan.asStateFlow()

  // Weekly Needed Items (No prices)
  private val _weeklyNeededItems = MutableStateFlow<List<WeeklyNeededItem>>(emptyList())
  val weeklyNeededItems: StateFlow<List<WeeklyNeededItem>> = _weeklyNeededItems.asStateFlow()

  // AI Chef Advice
  private val _aiChefAdvice = MutableStateFlow<String?>(
    "Aşçı Tavsiyesi: Dolabınız henüz boş. Aşağıdaki listeden dolabınızdaki malzemeleri seçin; size en uygun lezzetli tarifleri hemen bulalım!"
  )
  val aiChefAdvice: StateFlow<String?> = _aiChefAdvice.asStateFlow()

  // Feedback Notification Message
  private val _userMessage = MutableStateFlow<String?>(null)
  val userMessage: StateFlow<String?> = _userMessage.asStateFlow()

  // Daily Rotating and AI Refreshable Kitchen Tips
  private val _activeKitchenTips = MutableStateFlow<List<KitchenTip>>(emptyList())
  val activeKitchenTips: StateFlow<List<KitchenTip>> = _activeKitchenTips.asStateFlow()

  private val _isCustomAiRefreshedTips = MutableStateFlow(false)
  val isCustomAiRefreshedTips: StateFlow<Boolean> = _isCustomAiRefreshedTips.asStateFlow()

  val allPredefinedIngredients = SampleData.allIngredients
  val allRecipes = SampleData.allRecipes

  init {
    generateWeeklyNeeds()
    loadDailyKitchenTips()
  }

  private fun loadDailyKitchenTips() {
    val pool = KitchenTipsData.allTips
    if (pool.isNotEmpty()) {
      val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
      val total = pool.size
      val index1 = (dayOfYear * 3) % total
      val index2 = (dayOfYear * 3 + 1) % total
      val index3 = (dayOfYear * 3 + 2) % total
      _activeKitchenTips.value = listOf(pool[index1], pool[index2], pool[index3])
    }
  }

  fun refreshKitchenTips() {
    val pool = KitchenTipsData.allTips
    val selectedIds = _selectedIngredientIds.value
    val allIng = getAllIngredientsList()
    val inFridgeNames = allIng.filter { selectedIds.contains(it.id) }.map { it.name.lowercase() }

    // Check if any tip matches an ingredient in user's fridge
    val matchedTip = if (inFridgeNames.isNotEmpty()) {
      pool.firstOrNull { tip ->
        tip.relatedIngredient != null && inFridgeNames.any {
          it.contains(tip.relatedIngredient.lowercase()) || tip.relatedIngredient.lowercase().contains(it)
        }
      }
    } else null

    val remainingPool = if (matchedTip != null) pool.filter { it.id != matchedTip.id } else pool
    val randomOthers = remainingPool.shuffled().take(if (matchedTip != null) 2 else 3)
    val result = if (matchedTip != null) {
      listOf(matchedTip) + randomOthers
    } else {
      randomOthers
    }

    _activeKitchenTips.value = result
    _isCustomAiRefreshedTips.value = true
    _userMessage.value = if (matchedTip != null) {
      "Dolabınızdaki '${matchedTip.relatedIngredient}' için şeften tavsiyeler güncellendi ✨"
    } else {
      "Şeften tavsiyeler güncellendi ✨"
    }
  }

  // Combined ingredients list (predefined + custom added by user)
  fun getAllIngredientsList(): List<Ingredient> {
    return _customIngredients.value + allPredefinedIngredients
  }

  fun dismissWelcome() {
    _isWelcomeDismissed.value = true
  }

  fun showWelcomeAgain() {
    _isWelcomeDismissed.value = false
  }

  fun setTab(tab: ScreenTab) {
    _activeTab.value = tab
    _selectedRecipeForDetail.value = null
  }

  fun openRecipeDetail(recipe: Recipe) {
    _selectedRecipeForDetail.value = recipe
  }

  fun closeRecipeDetail() {
    _selectedRecipeForDetail.value = null
  }

  fun setPantrySearchQuery(query: String) {
    _pantrySearchQuery.value = query
  }

  fun setPantryCategory(category: IngredientCategory?) {
    _selectedPantryCategory.value = category
  }

  // Toggle single ingredient
  fun toggleIngredient(id: String) {
    val current = _selectedIngredientIds.value.toMutableSet()
    if (current.contains(id)) {
      current.remove(id)
    } else {
      current.add(id)
    }
    _selectedIngredientIds.value = current
    updateAiChefAdvice()
    generateWeeklyNeeds()
  }

  fun removeIngredient(id: String) {
    val current = _selectedIngredientIds.value.toMutableSet()
    current.remove(id)
    _selectedIngredientIds.value = current
    updateAiChefAdvice()
    generateWeeklyNeeds()
  }

  fun clearAllIngredients() {
    _selectedIngredientIds.value = emptySet()
    _userMessage.value = "Dolaptaki tüm malzemeler temizlendi"
    updateAiChefAdvice()
    generateWeeklyNeeds()
  }

  // Add custom ingredient directly into Dolap
  fun addCustomIngredientToPantry(name: String, category: IngredientCategory) {
    if (name.isBlank()) return
    val trimmedName = name.trim()
    val id = "custom_" + UUID.randomUUID().toString().take(8)
    val emoji = when (category) {
      IngredientCategory.SEBZE -> "🥬"
      IngredientCategory.ET_TAVUK -> "🥩"
      IngredientCategory.SUT_URUNLERI -> "🧀"
      IngredientCategory.BAKLIYAT -> "🌾"
      IngredientCategory.BAHARAT_SOS -> "🧂"
      IngredientCategory.DIGER -> "🥫"
    }

    val newIngredient = Ingredient(
      id = id,
      name = trimmedName,
      category = category,
      emoji = emoji
    )

    _customIngredients.value = listOf(newIngredient) + _customIngredients.value
    _selectedIngredientIds.value = _selectedIngredientIds.value + id
    _userMessage.value = "$trimmedName dolaba eklendi ✨"
    updateAiChefAdvice()
    generateWeeklyNeeds()
  }

  // AI Chef Advice update
  private fun updateAiChefAdvice() {
    val selectedIds = _selectedIngredientIds.value
    val allIng = getAllIngredientsList()
    val selectedNames = allIng.filter { selectedIds.contains(it.id) }.map { it.name }

    if (selectedNames.isEmpty()) {
      _aiChefAdvice.value = "Aşçı Tavsiyesi: Dolabınız henüz boş. Aşağıdaki listeden dolabınızdaki malzemeleri seçin; size en uygun lezzetli tarifleri hemen bulalım!"
      return
    }

    val matches = allRecipes.map { calculateMatch(it) }.sortedByDescending { it.matchPercentage }
    val topMatch = matches.firstOrNull()

    if (topMatch != null && topMatch.matchPercentage >= 70) {
      _aiChefAdvice.value = "Aşçı Tavsiyesi: Dolabınızdaki malzemelerle en uygun tarif '${topMatch.recipe.title}' (%${topMatch.matchPercentage} eşleşme). ${topMatch.recipe.chefTip}"
    } else {
      _aiChefAdvice.value = "Aşçı Tavsiyesi: Seçtiğiniz ${selectedNames.take(3).joinToString(", ")} gibi malzemelerle nefis tencere yemekleri veya sıcacık bir çorba hazırlayabilirsiniz."
    }
  }

  // Recipe Filters
  fun setRecipeSearchQuery(query: String) {
    _recipeSearchQuery.value = query
  }

  fun setFilterMaxTime(minutes: Int?) {
    _filterMaxTimeMinutes.value = if (_filterMaxTimeMinutes.value == minutes) null else minutes
  }

  fun setFilterDifficulty(difficulty: String?) {
    _filterDifficulty.value = if (_filterDifficulty.value == difficulty) null else difficulty
  }

  fun setFilterTag(tag: String?) {
    _filterTag.value = if (_filterTag.value == tag) null else tag
  }

  fun toggleFilterFullMatch() {
    _filterOnlyFullMatch.value = !_filterOnlyFullMatch.value
  }

  fun clearAllFilters() {
    _recipeSearchQuery.value = ""
    _filterMaxTimeMinutes.value = null
    _filterDifficulty.value = null
    _filterTag.value = null
    _filterOnlyFullMatch.value = false
  }

  // Favorites
  fun toggleFavorite(recipeId: String) {
    val current = _favoriteRecipeIds.value.toMutableSet()
    if (current.contains(recipeId)) {
      current.remove(recipeId)
      _userMessage.value = "Favorilerden kaldırıldı"
    } else {
      current.add(recipeId)
      _userMessage.value = "Favorilere eklendi ❤️"
    }
    _favoriteRecipeIds.value = current
  }

  // Calculate Match for a recipe
  fun calculateMatch(recipe: Recipe): RecipeMatch {
    val selectedIds = _selectedIngredientIds.value
    val matched = mutableListOf<RecipeIngredient>()
    val missing = mutableListOf<RecipeIngredient>()

    for (item in recipe.ingredients) {
      if (selectedIds.contains(item.ingredientId)) {
        matched.add(item)
      } else {
        missing.add(item)
      }
    }

    val mandatoryItems = recipe.ingredients.filter { !it.isOptional }
    val mandatoryMatchedCount = mandatoryItems.count { selectedIds.contains(it.ingredientId) }
    val percentage = if (mandatoryItems.isEmpty()) {
      100
    } else if (selectedIds.isEmpty()) {
      0
    } else {
      ((mandatoryMatchedCount.toDouble() / mandatoryItems.size.toDouble()) * 100).toInt()
    }

    val suggestion = when {
      selectedIds.isEmpty() -> "Dolabınıza malzeme ekleyerek bu tarifin eşleşme oranını görebilirsiniz."
      missing.isEmpty() -> "Dolabınızdaki tüm malzemelerle bu tarifi hemen pişirebilirsiniz!"
      missing.size == 1 -> "Sadece ${missing.first().name} eksik; diğer tüm ana malzemeler dolabınızda hazır."
      else -> "${missing.size} malzeme eksik; dolabınızdaki benzer malzemelerle uyarlayabilirsiniz."
    }

    return RecipeMatch(
      recipe = recipe,
      matchedIngredients = matched,
      missingIngredients = missing,
      matchPercentage = percentage,
      aiSuggestion = suggestion
    )
  }

  fun getFilteredRecipeMatches(): List<RecipeMatch> {
    val query = _recipeSearchQuery.value.trim().lowercase()
    val maxTime = _filterMaxTimeMinutes.value
    val difficulty = _filterDifficulty.value
    val tag = _filterTag.value
    val onlyFullMatch = _filterOnlyFullMatch.value
    val isAnyIngredientSelected = _selectedIngredientIds.value.isNotEmpty()

    val filtered = allRecipes
      .map { calculateMatch(it) }
      .filter { match ->
        val recipe = match.recipe
        val matchesQuery = query.isEmpty() ||
          recipe.title.lowercase().contains(query) ||
          recipe.description.lowercase().contains(query) ||
          recipe.ingredients.any { it.name.lowercase().contains(query) }

        val matchesTime = maxTime == null || (recipe.prepTimeMinutes + recipe.cookTimeMinutes) <= maxTime
        val matchesDifficulty = difficulty == null || recipe.difficulty.equals(difficulty, ignoreCase = true)
        val matchesTag = tag == null || recipe.tags.any { it.equals(tag, ignoreCase = true) }
        val matchesFull = !onlyFullMatch || match.missingIngredients.isEmpty()

        matchesQuery && matchesTime && matchesDifficulty && matchesTag && matchesFull
      }

    return if (!isAnyIngredientSelected) {
      // Malzeme seçili değilken tarifleri rastgele sırala
      filtered.sortedBy { kotlin.math.abs((it.recipe.id.hashCode() * 37 + 19) % 1000) }
    } else {
      // Malzeme seçildikçe uygunluğa göre sırala: en az eksik olan en üstte
      filtered.sortedWith(
        compareBy<RecipeMatch> { it.missingIngredients.count { ing -> !ing.isOptional } }
          .thenBy { it.missingIngredients.size }
          .thenByDescending { it.matchPercentage }
          .thenBy { it.recipe.prepTimeMinutes + it.recipe.cookTimeMinutes }
      )
    }
  }

  // Weekly Planner & Needs List
  fun updateWeeklyMeal(dayIndex: Int, isLunch: Boolean, recipeId: String?) {
    _weeklyPlan.value = _weeklyPlan.value.map { plan ->
      if (plan.dayIndex == dayIndex) {
        if (isLunch) plan.copy(lunchRecipeId = recipeId)
        else plan.copy(dinnerRecipeId = recipeId)
      } else {
        plan
      }
    }
    generateWeeklyNeeds()
    _userMessage.value = "Haftalık menü güncellendi"
  }

  fun randomizeWeeklyPlan() {
    val recipeIds = allRecipes.map { it.id }
    _weeklyPlan.value = _weeklyPlan.value.mapIndexed { index, plan ->
      val lunch = recipeIds[(index * 2) % recipeIds.size]
      val dinner = recipeIds[(index * 2 + 1) % recipeIds.size]
      plan.copy(lunchRecipeId = lunch, dinnerRecipeId = dinner)
    }
    generateWeeklyNeeds()
    _userMessage.value = "Dolaba uygun yeni haftalık menü oluşturuldu ✨"
  }

  fun generateWeeklyNeeds() {
    val currentSelected = _selectedIngredientIds.value
    val allNeededRecipes = _weeklyPlan.value.flatMap {
      listOfNotNull(it.lunchRecipeId, it.dinnerRecipeId)
    }.distinct()

    val recipes = allRecipes.filter { allNeededRecipes.contains(it.id) }
    val neededList = mutableListOf<WeeklyNeededItem>()

    for (recipe in recipes) {
      for (ingredient in recipe.ingredients) {
        if (!currentSelected.contains(ingredient.ingredientId)) {
          val alreadyAdded = neededList.any { it.name.equals(ingredient.name, ignoreCase = true) }
          if (!alreadyAdded) {
            neededList.add(
              WeeklyNeededItem(
                id = UUID.randomUUID().toString(),
                name = ingredient.name,
                category = ingredient.category.title,
                amount = ingredient.amount,
                recipeTitle = recipe.title,
                isChecked = false
              )
            )
          }
        }
      }
    }

    _weeklyNeededItems.value = neededList
  }

  fun toggleNeededItem(id: String) {
    _weeklyNeededItems.value = _weeklyNeededItems.value.map {
      if (it.id == id) it.copy(isChecked = !it.isChecked) else it
    }
  }

  fun toggleDietPreference(preference: String) {
    val current = _userSettings.value.dietaryPreferences.toMutableSet()
    if (current.contains(preference)) {
      current.remove(preference)
    } else {
      current.add(preference)
    }
    _userSettings.value = _userSettings.value.copy(dietaryPreferences = current)
  }

  fun toggleAiAssistance(enabled: Boolean) {
    _userSettings.value = _userSettings.value.copy(aiAssistanceEnabled = enabled)
    _userMessage.value = if (enabled) "Yapay Zeka Aşçı desteği devrede ✨" else "Yapay zeka önerileri kapatıldı"
  }

  fun clearUserMessage() {
    _userMessage.value = null
  }
}
