package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ChangeCircle
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.Recipe
import com.example.data.WeeklyDayPlan
import com.example.data.WeeklyNeededItem
import com.example.ui.components.DishImage
import com.example.ui.theme.DarkGreen
import com.example.ui.theme.DarkGreenContainer
import com.example.ui.theme.WarmOrange
import com.example.ui.theme.WarmOrangeContainer
import com.example.viewmodel.AppViewModel

@Composable
fun WeeklyPlanScreen(
  viewModel: AppViewModel,
  onRecipeClick: (Recipe) -> Unit,
  modifier: Modifier = Modifier
) {
  val weeklyPlan by viewModel.weeklyPlan.collectAsState()
  val neededItems by viewModel.weeklyNeededItems.collectAsState()

  var selectedTabIndex by remember { mutableIntStateOf(0) }
  var changeMealDialogTarget by remember { mutableStateOf<Pair<Int, Boolean>?>(null) }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .testTag("weekly_plan_screen")
  ) {
    // Header
    Surface(
      color = MaterialTheme.colorScheme.surface,
      shadowElevation = 2.dp,
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 14.dp)
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.fillMaxWidth()
        ) {
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
              .size(36.dp)
              .background(DarkGreenContainer, CircleShape)
          ) {
            Icon(
              imageVector = Icons.Default.CalendarMonth,
              contentDescription = null,
              tint = DarkGreen,
              modifier = Modifier.size(20.dp)
            )
          }
          Spacer(modifier = Modifier.width(10.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "Haftalık Yemek Programı",
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface
            )
            Text(
              text = "7 günlük öğle & akşam menünüz ve ihtiyaç listesi",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }

          OutlinedButton(
            onClick = { viewModel.randomizeWeeklyPlan() },
            shape = RoundedCornerShape(12.dp),
            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
            modifier = Modifier.testTag("shuffle_weekly_plan_btn")
          ) {
            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = DarkGreen, modifier = Modifier.size(15.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text("Akıllı Menü", fontSize = 11.sp, color = DarkGreen, fontWeight = FontWeight.Bold)
          }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Tabs: 7 Günlük Menü / İhtiyaç Olan Malzemeler
        TabRow(
          selectedTabIndex = selectedTabIndex,
          containerColor = MaterialTheme.colorScheme.surface,
          contentColor = WarmOrange,
          indicator = { tabPositions ->
            TabRowDefaults.SecondaryIndicator(
              modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
              color = WarmOrange
            )
          }
        ) {
          Tab(
            selected = selectedTabIndex == 0,
            onClick = { selectedTabIndex = 0 },
            text = {
              Text(
                text = "7 Günlük Takvim",
                fontWeight = if (selectedTabIndex == 0) FontWeight.Bold else FontWeight.Normal
              )
            }
          )
          Tab(
            selected = selectedTabIndex == 1,
            onClick = { selectedTabIndex = 1 },
            text = {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = "İhtiyaç Malzemeleri",
                  fontWeight = if (selectedTabIndex == 1) FontWeight.Bold else FontWeight.Normal
                )
                if (neededItems.isNotEmpty()) {
                  Spacer(modifier = Modifier.width(6.dp))
                  Surface(
                    shape = CircleShape,
                    color = WarmOrange,
                    modifier = Modifier.size(18.dp)
                  ) {
                    Box(contentAlignment = Alignment.Center) {
                      Text(
                        text = "${neededItems.count { !it.isChecked }}",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                      )
                    }
                  }
                }
              }
            }
          )
        }
      }
    }

    if (selectedTabIndex == 0) {
      // 7 Days List
      LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier.fillMaxSize()
      ) {
        items(weeklyPlan, key = { it.dayIndex }) { dayPlan ->
          DayPlanCard(
            dayPlan = dayPlan,
            viewModel = viewModel,
            onRecipeClick = onRecipeClick,
            onChangeMeal = { isLunch ->
              changeMealDialogTarget = Pair(dayPlan.dayIndex, isLunch)
            }
          )
        }
      }
    } else {
      // Needed items for this weekly plan (NO PRICES)
      WeeklyNeedsSection(
        neededItems = neededItems,
        onToggle = { viewModel.toggleNeededItem(it) }
      )
    }
  }

  // Change Meal Recipe Selection Dialog
  changeMealDialogTarget?.let { (dayIndex, isLunch) ->
    MealSelectorDialog(
      dayIndex = dayIndex,
      isLunch = isLunch,
      recipes = viewModel.allRecipes,
      onSelectRecipe = { recipeId ->
        viewModel.updateWeeklyMeal(dayIndex, isLunch, recipeId)
        changeMealDialogTarget = null
      },
      onDismiss = { changeMealDialogTarget = null }
    )
  }
}

@Composable
private fun DayPlanCard(
  dayPlan: WeeklyDayPlan,
  viewModel: AppViewModel,
  onRecipeClick: (Recipe) -> Unit,
  onChangeMeal: (Boolean) -> Unit
) {
  val lunchRecipe = viewModel.allRecipes.find { it.id == dayPlan.lunchRecipeId }
  val dinnerRecipe = viewModel.allRecipes.find { it.id == dayPlan.dinnerRecipeId }

  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("day_card_${dayPlan.dayIndex}")
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Surface(
            shape = RoundedCornerShape(8.dp),
            color = if (dayPlan.dayIndex == 0) WarmOrange else DarkGreen
          ) {
            Text(
              text = dayPlan.dayName,
              color = Color.White,
              fontSize = 13.sp,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
            )
          }
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = dayPlan.dateLabel,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      // Lunch Item
      MealRowItem(
        mealTitle = "Öğle Yemeği",
        mealIcon = Icons.Default.WbSunny,
        mealIconTint = WarmOrange,
        recipe = lunchRecipe,
        onRecipeClick = { lunchRecipe?.let { onRecipeClick(it) } },
        onChangeClick = { onChangeMeal(true) }
      )

      Box(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 10.dp)
          .height(1.dp)
          .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
      )

      // Dinner Item
      MealRowItem(
        mealTitle = "Akşam Yemeği",
        mealIcon = Icons.Default.NightsStay,
        mealIconTint = DarkGreen,
        recipe = dinnerRecipe,
        onRecipeClick = { dinnerRecipe?.let { onRecipeClick(it) } },
        onChangeClick = { onChangeMeal(false) }
      )
    }
  }
}

@Composable
private fun MealRowItem(
  mealTitle: String,
  mealIcon: androidx.compose.ui.graphics.vector.ImageVector,
  mealIconTint: Color,
  recipe: Recipe?,
  onRecipeClick: () -> Unit,
  onChangeClick: () -> Unit
) {
  Row(
    verticalAlignment = Alignment.CenterVertically,
    modifier = Modifier.fillMaxWidth()
  ) {
    if (recipe != null) {
      DishImage(
        recipe = recipe,
        placeholderEmojiSize = 24.sp,
        modifier = Modifier
          .size(54.dp)
          .clip(RoundedCornerShape(12.dp))
          .clickable { onRecipeClick() }
      )

      Spacer(modifier = Modifier.width(12.dp))

      Column(
        modifier = Modifier
          .weight(1f)
          .clickable { onRecipeClick() }
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(imageVector = mealIcon, contentDescription = null, tint = mealIconTint, modifier = Modifier.size(13.dp))
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = mealTitle,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
        Text(
          text = recipe.title,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Default.Schedule, contentDescription = null, tint = WarmOrange, modifier = Modifier.size(12.dp))
          Spacer(modifier = Modifier.width(3.dp))
          Text(
            text = "${recipe.prepTimeMinutes + recipe.cookTimeMinutes} dk • ${recipe.caloriesPerServing} kcal",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }
    } else {
      Column(modifier = Modifier.weight(1f)) {
        Text(text = mealTitle, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = "Yemek Seçilmedi", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
      }
    }

    IconButton(
      onClick = onChangeClick,
      modifier = Modifier.size(36.dp).testTag("change_meal_btn")
    ) {
      Icon(
        imageVector = Icons.Default.ChangeCircle,
        contentDescription = "Yemeği Değiştir",
        tint = WarmOrange,
        modifier = Modifier.size(24.dp)
      )
    }
  }
}

@Composable
private fun WeeklyNeedsSection(
  neededItems: List<WeeklyNeededItem>,
  onToggle: (String) -> Unit
) {
  val grouped = neededItems.groupBy { it.category }
  val checkedCount = neededItems.count { it.isChecked }

  if (neededItems.isEmpty()) {
    Box(
      contentAlignment = Alignment.Center,
      modifier = Modifier
        .fillMaxSize()
        .padding(32.dp)
    ) {
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "🎉", fontSize = 48.sp)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
          text = "Dolabınız Tam Teşekküllü!",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = "Haftalık menüdeki tüm yemekler için gerekli malzemeler dolabınızda zaten mevcut.",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center
        )
      }
    }
  } else {
    LazyColumn(
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
      modifier = Modifier.fillMaxSize()
    ) {
      item {
        Card(
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = WarmOrangeContainer.copy(alpha = 0.5f)),
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(Icons.Default.Checklist, contentDescription = null, tint = WarmOrange, modifier = Modifier.size(22.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text(
                text = "Haftalık Program İhtiyaçları",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = WarmOrange
              )
              Text(
                text = "Dolabınızda bulunmayan malzemeler listelendi ($checkedCount/${neededItems.size} temin edildi)",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
              )
            }
          }
        }
      }

      grouped.forEach { (categoryName, items) ->
        item {
          Text(
            text = categoryName,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = DarkGreen,
            modifier = Modifier.padding(start = 4.dp, top = 8.dp)
          )
        }

        items(items, key = { it.id }) { item ->
          Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(
              containerColor = if (item.isChecked) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f) else MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = if (item.isChecked) 0.dp else 1.dp),
            modifier = Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(14.dp))
              .clickable { onToggle(item.id) }
              .testTag("needed_item_${item.id}")
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Checkbox(
                checked = item.isChecked,
                onCheckedChange = { onToggle(item.id) },
                colors = CheckboxDefaults.colors(
                  checkedColor = DarkGreen,
                  checkmarkColor = Color.White
                )
              )
              Spacer(modifier = Modifier.width(6.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = item.name,
                  style = MaterialTheme.typography.bodyMedium,
                  fontWeight = if (item.isChecked) FontWeight.Normal else FontWeight.SemiBold,
                  textDecoration = if (item.isChecked) TextDecoration.LineThrough else TextDecoration.None
                )
                Text(
                  text = "${item.amount} • ${item.recipeTitle}",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun MealSelectorDialog(
  dayIndex: Int,
  isLunch: Boolean,
  recipes: List<Recipe>,
  onSelectRecipe: (String) -> Unit,
  onDismiss: () -> Unit
) {
  Dialog(onDismissRequest = onDismiss) {
    Card(
      shape = RoundedCornerShape(24.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
      modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 16.dp)
    ) {
      Column(modifier = Modifier.padding(20.dp)) {
        Text(
          text = if (isLunch) "Öğle Yemeği Seçin" else "Akşam Yemeği Seçin",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface
        )
        Text(
          text = "Aşağıdaki Türk mutfağı tariflerinden birini menüye ekleyin:",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(14.dp))

        LazyColumn(
          verticalArrangement = Arrangement.spacedBy(8.dp),
          modifier = Modifier.height(320.dp)
        ) {
          items(recipes, key = { it.id }) { recipe ->
            Card(
              shape = RoundedCornerShape(14.dp),
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
              modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .clickable { onSelectRecipe(recipe.id) }
            ) {
              Row(
                modifier = Modifier.padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                DishImage(
                  recipe = recipe,
                  placeholderEmojiSize = 22.sp,
                  modifier = Modifier.size(46.dp).clip(RoundedCornerShape(10.dp))
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                  Text(text = recipe.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                  Text(text = "${recipe.difficulty} • ${recipe.prepTimeMinutes + recipe.cookTimeMinutes} dk", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(
          onClick = onDismiss,
          modifier = Modifier.align(Alignment.End)
        ) {
          Text("Kapat", color = WarmOrange)
        }
      }
    }
  }
}
