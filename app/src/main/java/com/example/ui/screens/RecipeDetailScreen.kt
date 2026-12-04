package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Recipe
import com.example.data.ScreenTab
import com.example.ui.components.DishImage
import com.example.ui.theme.DarkGreen
import com.example.ui.theme.DarkGreenContainer
import com.example.ui.theme.WarmOrange
import com.example.ui.theme.WarmOrangeContainer
import com.example.viewmodel.AppViewModel

@Composable
fun RecipeDetailScreen(
  recipe: Recipe,
  viewModel: AppViewModel,
  onBackClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  BackHandler { onBackClick() }

  val selectedIngredientIds by viewModel.selectedIngredientIds.collectAsState()
  val favoriteIds by viewModel.favoriteRecipeIds.collectAsState()
  val isFavorite = favoriteIds.contains(recipe.id)

  val match = viewModel.calculateMatch(recipe)
  val missingIngredients = match.missingIngredients

  var currentServings by remember { mutableIntStateOf(recipe.defaultServings) }
  val completedSteps = remember { mutableStateMapOf<Int, Boolean>() }
  val scrollState = rememberScrollState()

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .verticalScroll(scrollState)
      .testTag("recipe_detail_screen")
  ) {
    // Large Photo Container with Navigation Bar
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(300.dp)
    ) {
      DishImage(
        recipe = recipe,
        placeholderEmojiSize = 64.sp,
        modifier = Modifier
          .fillMaxSize()
          .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
      )

      // Gradient overlay at top
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(90.dp)
          .background(
            brush = Brush.verticalGradient(
              colors = listOf(Color.Black.copy(alpha = 0.6f), Color.Transparent)
            )
          )
      )

      // Top Action Buttons
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = 16.dp, start = 16.dp, end = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Surface(
          shape = CircleShape,
          color = Color.White.copy(alpha = 0.9f),
          shadowElevation = 4.dp,
          modifier = Modifier.size(44.dp)
        ) {
          IconButton(
            onClick = onBackClick,
            modifier = Modifier.testTag("recipe_detail_back_btn")
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = "Geri",
              tint = MaterialTheme.colorScheme.onSurface
            )
          }
        }

        Surface(
          shape = CircleShape,
          color = Color.White.copy(alpha = 0.9f),
          shadowElevation = 4.dp,
          modifier = Modifier.size(44.dp)
        ) {
          IconButton(
            onClick = { viewModel.toggleFavorite(recipe.id) },
            modifier = Modifier.testTag("recipe_detail_fav_btn")
          ) {
            Icon(
              imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
              contentDescription = "Favori",
              tint = if (isFavorite) WarmOrange else Color.Gray
            )
          }
        }
      }
    }

    // Main Details Body
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
      // Tags
      Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        recipe.tags.forEach { tag ->
          Surface(
            shape = RoundedCornerShape(8.dp),
            color = WarmOrangeContainer
          ) {
            Text(
              text = tag,
              color = WarmOrange,
              fontSize = 12.sp,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      // Title & Description
      Text(
        text = recipe.title,
        style = MaterialTheme.typography.headlineLarge,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onBackground
      )

      Spacer(modifier = Modifier.height(6.dp))

      Text(
        text = recipe.description,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        lineHeight = 22.sp
      )

      Spacer(modifier = Modifier.height(18.dp))

      // Quick Info Row: Time, Portions, Calories
      Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp, horizontal = 16.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          // Time
          Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(Icons.Default.Schedule, contentDescription = null, tint = WarmOrange, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "${recipe.prepTimeMinutes + recipe.cookTimeMinutes} dk",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
              )
            }
            Text("Hazırlık + Pişirme", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
          }

          Box(modifier = Modifier.width(1.dp).height(30.dp).background(MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)))

          // Servings Controller
          Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier
                  .size(24.dp)
                  .clickable { if (currentServings > 1) currentServings-- }
              ) {
                Icon(Icons.Default.Remove, contentDescription = "Azalt", modifier = Modifier.padding(4.dp))
              }
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "$currentServings Kişi",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
              )
              Spacer(modifier = Modifier.width(6.dp))
              Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier
                  .size(24.dp)
                  .clickable { if (currentServings < 12) currentServings++ }
              ) {
                Icon(Icons.Default.Add, contentDescription = "Arttır", modifier = Modifier.padding(4.dp))
              }
            }
            Text("Porsiyon", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
          }

          Box(modifier = Modifier.width(1.dp).height(30.dp).background(MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)))

          // Calories
          Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(Icons.Default.LocalFireDepartment, contentDescription = null, tint = WarmOrange, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "${recipe.caloriesPerServing}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
              )
            }
            Text("kcal / porsiyon", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
          }
        }
      }

      // Background AI Chef Insight Card
      if (recipe.aiChefInsight.isNotEmpty()) {
        Spacer(modifier = Modifier.height(18.dp))
        Card(
          shape = RoundedCornerShape(20.dp),
          colors = CardDefaults.cardColors(containerColor = DarkGreenContainer.copy(alpha = 0.6f)),
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
          ) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier
                .size(36.dp)
                .background(DarkGreen, CircleShape)
            ) {
              Icon(
                imageVector = Icons.Default.AutoAwesome,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp)
              )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
              Text(
                text = "Yapay Zeka Aşçı Analizi",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = DarkGreen
              )
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = recipe.aiChefInsight,
                style = MaterialTheme.typography.bodyMedium,
                color = DarkGreen,
                lineHeight = 20.sp
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(24.dp))

      // Section: Malzemeler
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = "Gerekli Malzemeler",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface
        )

        Surface(
          shape = RoundedCornerShape(10.dp),
          color = if (missingIngredients.isEmpty()) DarkGreenContainer else WarmOrangeContainer
        ) {
          Text(
            text = if (missingIngredients.isEmpty()) "Tümü Dolapta Var ✓" else "${missingIngredients.size} Malzeme Eksik !",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = if (missingIngredients.isEmpty()) DarkGreen else WarmOrange,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
          )
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      // Ingredients List
      Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          recipe.ingredients.forEachIndexed { index, item ->
            val hasInPantry = selectedIngredientIds.contains(item.ingredientId)

            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
            ) {
              if (hasInPantry) {
                Surface(
                  shape = CircleShape,
                  color = DarkGreenContainer,
                  modifier = Modifier.size(26.dp)
                ) {
                  Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Evde Var",
                    tint = DarkGreen,
                    modifier = Modifier.padding(5.dp)
                  )
                }
              } else {
                Surface(
                  shape = CircleShape,
                  color = WarmOrangeContainer,
                  modifier = Modifier.size(26.dp)
                ) {
                  Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = "Eksik",
                    tint = WarmOrange,
                    modifier = Modifier.padding(6.dp)
                  )
                }
              }

              Spacer(modifier = Modifier.width(12.dp))

              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = item.name,
                  style = MaterialTheme.typography.bodyMedium,
                  fontWeight = FontWeight.SemiBold,
                  color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                  text = scaleIngredientAmount(item.amount, currentServings, recipe.defaultServings),
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
              }

              Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (hasInPantry) DarkGreenContainer.copy(alpha = 0.6f) else WarmOrangeContainer.copy(alpha = 0.6f)
              ) {
                Text(
                  text = if (hasInPantry) "Dolapta Var ✓" else "Eksik",
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Bold,
                  color = if (hasInPantry) DarkGreen else WarmOrange,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
              }
            }

            if (index < recipe.ingredients.lastIndex) {
              Box(
                modifier = Modifier
                  .fillMaxWidth()
                  .height(1.dp)
                  .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(24.dp))

      // Section: Adım Adım Yapılışı
      Text(
        text = "Adım Adım Hazırlanışı",
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface
      )

      Spacer(modifier = Modifier.height(12.dp))

      recipe.steps.forEachIndexed { index, step ->
        val isDone = completedSteps[index] == true

        Card(
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(
            containerColor = if (isDone) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f) else MaterialTheme.colorScheme.surface
          ),
          elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable { completedSteps[index] = !isDone }
            .testTag("recipe_step_$index")
        ) {
          Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top
          ) {
            Surface(
              shape = CircleShape,
              color = if (isDone) DarkGreen else WarmOrange,
              modifier = Modifier.size(28.dp)
            ) {
              Box(contentAlignment = Alignment.Center) {
                if (isDone) {
                  Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                } else {
                  Text(
                    text = "${index + 1}",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                  )
                }
              }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
              text = step,
              style = MaterialTheme.typography.bodyMedium,
              color = if (isDone) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
              textDecoration = if (isDone) TextDecoration.LineThrough else TextDecoration.None,
              lineHeight = 22.sp,
              modifier = Modifier.weight(1f)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      // Chef Tip Card
      Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = WarmOrangeContainer.copy(alpha = 0.6f)),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier.padding(16.dp),
          verticalAlignment = Alignment.Top
        ) {
          Icon(
            imageVector = Icons.Default.Lightbulb,
            contentDescription = null,
            tint = WarmOrange,
            modifier = Modifier.size(24.dp)
          )
          Spacer(modifier = Modifier.width(12.dp))
          Column {
            Text(
              text = "Aşçının Püf Noktası",
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.Bold,
              color = WarmOrange
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = recipe.chefTip,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
              lineHeight = 20.sp
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(24.dp))

      // Action Buttons: Favorilere Ekle + Haftalık Menüye Git
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        OutlinedButton(
          onClick = { viewModel.toggleFavorite(recipe.id) },
          shape = RoundedCornerShape(16.dp),
          modifier = Modifier
            .weight(1f)
            .height(52.dp)
            .testTag("recipe_detail_fav_action_btn")
        ) {
          Icon(
            imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
            contentDescription = null,
            tint = if (isFavorite) WarmOrange else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(18.dp)
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = if (isFavorite) "Favorilerde ❤️" else "Favorilere Ekle",
            fontWeight = FontWeight.Bold,
            color = if (isFavorite) WarmOrange else MaterialTheme.colorScheme.onSurface
          )
        }

        Button(
          onClick = {
            viewModel.updateWeeklyMeal(0, false, recipe.id)
            viewModel.setTab(ScreenTab.WEEKLY_PLAN)
          },
          shape = RoundedCornerShape(16.dp),
          colors = ButtonDefaults.buttonColors(containerColor = DarkGreen),
          modifier = Modifier
            .weight(1f)
            .height(52.dp)
            .testTag("add_to_weekly_menu_btn")
        ) {
          Icon(Icons.Default.CalendarMonth, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.width(6.dp))
          Text("Menüye Ekle", fontWeight = FontWeight.Bold)
        }
      }

      Spacer(modifier = Modifier.height(32.dp))
    }
  }
}

internal fun scaleIngredientAmount(original: String, currentServings: Int, defaultServings: Int): String {
  if (currentServings == defaultServings || defaultServings <= 0) return original

  val ratio = currentServings.toDouble() / defaultServings.toDouble()
  val regex = Regex("""^([0-9]+(?:[\.,][0-9]+)?)(.*)$""")
  val match = regex.find(original.trim())

  if (match != null) {
    val rawNumStr = match.groupValues[1].replace(',', '.')
    val unitAndRest = match.groupValues[2]
    val num = rawNumStr.toDoubleOrNull()
    if (num != null) {
      val scaled = num * ratio
      val formattedNum = if (scaled % 1.0 == 0.0) {
        scaled.toInt().toString()
      } else {
        String.format(java.util.Locale.US, "%.1f", scaled).trimEnd('0').trimEnd('.')
      }
      return "$formattedNum$unitAndRest"
    }
  }

  if (original.startsWith("Yarım ", ignoreCase = true)) {
    val rest = original.substring(6)
    val scaled = 0.5 * ratio
    val formattedNum = if (scaled % 1.0 == 0.0) {
      scaled.toInt().toString()
    } else {
      String.format(java.util.Locale.US, "%.1f", scaled).trimEnd('0').trimEnd('.')
    }
    return "$formattedNum $rest"
  }

  return original
}
