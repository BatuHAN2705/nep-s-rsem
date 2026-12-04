package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.data.Recipe
import com.example.data.RecipeImageResolver
import com.example.data.RecipeMatch
import com.example.data.VerifiedRecipeImages
import kotlinx.coroutines.delay
import com.example.ui.theme.DarkGreenContainer
import com.example.ui.theme.BadgeGreen
import com.example.ui.theme.BadgeGreenBg
import com.example.ui.theme.BadgeOrange
import com.example.ui.theme.BadgeOrangeBg
import com.example.ui.theme.DarkGreen
import com.example.ui.theme.WarmOrange
import com.example.ui.theme.WarmOrangeContainer

@Composable
fun MatchBadge(
  matchPercentage: Int,
  missingCount: Int,
  modifier: Modifier = Modifier
) {
  val (bgColor, textColor, text, icon) = when {
    missingCount == 0 -> {
      Quadruple(BadgeGreenBg, BadgeGreen, "Tam Eşleşme (%100)", Icons.Default.CheckCircle)
    }
    missingCount == 1 -> {
      Quadruple(BadgeOrangeBg, BadgeOrange, "1 malzeme eksik (%$matchPercentage)", Icons.Default.Warning)
    }
    else -> {
      Quadruple(BadgeOrangeBg, BadgeOrange, "$missingCount eksik (%$matchPercentage)", Icons.Default.Warning)
    }
  }

  Surface(
    color = bgColor,
    shape = RoundedCornerShape(12.dp),
    modifier = modifier
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = textColor,
        modifier = Modifier.size(13.dp)
      )
      Spacer(modifier = Modifier.width(4.dp))
      Text(
        text = text,
        color = textColor,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold
      )
    }
  }
}

private data class Quadruple<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

@Composable
fun DishImage(
  recipe: Recipe,
  modifier: Modifier = Modifier,
  contentScale: ContentScale = ContentScale.Crop,
  placeholderEmojiSize: TextUnit = 42.sp
) {
  val context = LocalContext.current
  val imageLoader = remember(context) {
    RecipeImageResolver.getImageLoader(context)
  }
  val directUrl = remember(recipe.id, recipe.imageUrl) {
    recipe.imageUrl.ifBlank { VerifiedRecipeImages.urls[recipe.id].orEmpty() }
  }
  val resolvedUrl = if (directUrl.isNotBlank()) {
    directUrl
  } else {
    produceState<String?>(
      initialValue = RecipeImageResolver.getCachedUrl(context, recipe.id),
      key1 = recipe.id
    ) {
      if (value.isNullOrBlank()) {
        value = RecipeImageResolver.resolveImageUrl(context, recipe)
      }
    }.value
  }

  var retryCount by remember(recipe.id) { mutableIntStateOf(0) }
  var hasError by remember(recipe.id, retryCount) { androidx.compose.runtime.mutableStateOf(false) }

  LaunchedEffect(hasError, retryCount) {
    if (hasError && retryCount < 2) {
      delay(1200L)
      retryCount += 1
    }
  }

  val fallbackBrush = remember(recipe.id) {
    val hash = kotlin.math.abs(recipe.id.hashCode())
    val palettePairs = listOf(
      WarmOrangeContainer to Color(0xFFFFE5D4),
      DarkGreenContainer to Color(0xFFD6ECD9),
      Color(0xFFFFF3E0) to Color(0xFFFFE0B2),
      Color(0xFFF3E5F5) to Color(0xFFE1BEE7),
      Color(0xFFE0F2F1) to Color(0xFFB2DFDB)
    )
    val pair = palettePairs[hash % palettePairs.size]
    Brush.linearGradient(colors = listOf(pair.first, pair.second))
  }

  val placeholderContent: @Composable () -> Unit = {
    Box(
      contentAlignment = Alignment.Center,
      modifier = Modifier
        .fillMaxSize()
        .background(fallbackBrush)
    ) {
      Text(
        text = recipe.emoji,
        fontSize = placeholderEmojiSize
      )
    }
  }

  if (resolvedUrl.isNullOrBlank()) {
    Box(modifier = modifier) {
      placeholderContent()
    }
  } else {
    SubcomposeAsyncImage(
      model = ImageRequest.Builder(context)
        .data(resolvedUrl)
        .memoryCacheKey("${recipe.id}_$retryCount")
        .diskCacheKey(recipe.id)
        .setParameter("retry", retryCount, memoryCacheKey = null)
        .crossfade(true)
        .build(),
      imageLoader = imageLoader,
      contentDescription = recipe.title,
      contentScale = contentScale,
      onError = { hasError = true },
      onSuccess = { hasError = false },
      loading = { placeholderContent() },
      error = { placeholderContent() },
      modifier = modifier
    )
  }
}

@Composable
fun RecipeCard(
  recipeMatch: RecipeMatch,
  isFavorite: Boolean,
  onRecipeClick: () -> Unit,
  onFavoriteClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  val recipe = recipeMatch.recipe

  Card(
    shape = RoundedCornerShape(20.dp),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp, pressedElevation = 4.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(20.dp))
      .clickable { onRecipeClick() }
      .testTag("recipe_card_${recipe.id}")
  ) {
    Column {
      // Photo Container
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(180.dp)
      ) {
        DishImage(
          recipe = recipe,
          modifier = Modifier.fillMaxWidth().height(180.dp)
        )

        // Gradient overlay at top for contrast
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(
              brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                colors = listOf(Color.Black.copy(alpha = 0.45f), Color.Transparent)
              )
            )
        )

        // Top badges: Match Badge on left, Favorite on right
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          MatchBadge(
            matchPercentage = recipeMatch.matchPercentage,
            missingCount = recipeMatch.missingIngredients.size
          )

          Surface(
            shape = CircleShape,
            color = Color.White.copy(alpha = 0.92f),
            shadowElevation = 2.dp,
            modifier = Modifier.size(36.dp)
          ) {
            IconButton(
              onClick = onFavoriteClick,
              modifier = Modifier.size(36.dp).testTag("fav_btn_${recipe.id}")
            ) {
              Icon(
                imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                contentDescription = if (isFavorite) "Favorilerden Çıkar" else "Favorilere Ekle",
                tint = if (isFavorite) WarmOrange else Color.Gray,
                modifier = Modifier.size(20.dp)
              )
            }
          }
        }

        // Quick tags at bottom-left of photo
        Row(
          modifier = Modifier
            .align(Alignment.BottomStart)
            .padding(12.dp),
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          recipe.tags.take(2).forEach { tag ->
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = Color.Black.copy(alpha = 0.65f)
            ) {
              Text(
                text = tag,
                color = Color.White,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
              )
            }
          }
        }
      }

      // Details Section
      Column(
        modifier = Modifier.padding(16.dp)
      ) {
        Text(
          text = recipe.title,
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
          text = recipe.description,
          style = MaterialTheme.typography.bodySmall,
          fontWeight = FontWeight.Medium,
          color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
          maxLines = 2,
          overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Info chips row (Time, Difficulty, Calories)
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
          ) {
            Icon(
              imageVector = Icons.Default.Schedule,
              contentDescription = null,
              tint = WarmOrange,
              modifier = Modifier.size(15.dp)
            )
            Text(
              text = "${recipe.prepTimeMinutes + recipe.cookTimeMinutes} dk",
              style = MaterialTheme.typography.bodySmall,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface
            )
          }

          Surface(
            shape = RoundedCornerShape(6.dp),
            color = MaterialTheme.colorScheme.surfaceVariant
          ) {
            Text(
              text = recipe.difficulty,
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
            )
          }

          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
          ) {
            Icon(
              imageVector = Icons.Default.LocalFireDepartment,
              contentDescription = null,
              tint = WarmOrange,
              modifier = Modifier.size(15.dp)
            )
            Text(
              text = "${recipe.caloriesPerServing} kcal",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
        }

        // AI insight snippet
        if (recipeMatch.aiSuggestion.isNotEmpty()) {
          Spacer(modifier = Modifier.height(8.dp))
          Surface(
            color = DarkGreen.copy(alpha = 0.08f),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(
                imageVector = Icons.Default.AutoAwesome,
                contentDescription = null,
                tint = DarkGreen,
                modifier = Modifier.size(14.dp)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = recipeMatch.aiSuggestion,
                fontSize = 11.sp,
                color = DarkGreen,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
            }
          }
        }
      }
    }
  }
}
