package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Kitchen
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Ingredient
import com.example.data.IngredientCategory
import com.example.ui.theme.DarkGreen
import com.example.ui.theme.DarkGreenContainer
import com.example.ui.theme.WarmOrange
import com.example.ui.theme.WarmOrangeContainer
import com.example.viewmodel.AppViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PantryScreen(
  viewModel: AppViewModel,
  onShowRecipesClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  val selectedIds by viewModel.selectedIngredientIds.collectAsState()
  val searchQuery by viewModel.pantrySearchQuery.collectAsState()
  val activeCategory by viewModel.selectedPantryCategory.collectAsState()
  val aiAdvice by viewModel.aiChefAdvice.collectAsState()

  val matchingRecipeCount = viewModel.getFilteredRecipeMatches().size

  val allAvailableIngredients = viewModel.getAllIngredientsList()
  val displayedIngredients = allAvailableIngredients.filter { ingredient ->
    val matchesCategory = activeCategory == null || ingredient.category == activeCategory
    val matchesSearch = searchQuery.isBlank() || ingredient.name.contains(searchQuery, ignoreCase = true)
    matchesCategory && matchesSearch
  }

  val inFridgeIngredients = allAvailableIngredients.filter { selectedIds.contains(it.id) }

  Box(modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
    // Entire screen is one unified LazyColumn for smooth, fluid scrolling
    LazyColumn(
      contentPadding = PaddingValues(bottom = 110.dp),
      modifier = Modifier
        .fillMaxSize()
        .testTag("pantry_screen")
    ) {
      // 1. Header Section
      item {
        PantryHeader(
          searchQuery = searchQuery,
          onSearchChange = { viewModel.setPantrySearchQuery(it) }
        )
      }

      // 2. AI Chef Advice Card
      if (!aiAdvice.isNullOrBlank()) {
        item {
          AiChefCard(advice = aiAdvice!!)
        }
      }

      // 4. In-Fridge Selected Ingredients Strip
      item {
        InFridgeStrip(
          ingredients = inFridgeIngredients,
          onRemove = { viewModel.removeIngredient(it.id) },
          onClearAll = { viewModel.clearAllIngredients() }
        )
      }

      // 5. Category Filter Row
      item {
        CategorySelectorRow(
          selectedCategory = activeCategory,
          onSelectCategory = { viewModel.setPantryCategory(it) }
        )
      }

      // 6. Section Header
      item {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = if (activeCategory == null) "Tüm Malzemeler (${displayedIngredients.size})" else "${activeCategory?.title} (${displayedIngredients.size})",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
          )
          Text(
            text = "Dokunarak ekle / çıkar",
            style = MaterialTheme.typography.labelSmall,
            color = DarkGreen
          )
        }
      }

      // 7. Ingredient Chips Flow Grid
      item {
        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
        ) {
          displayedIngredients.forEach { ingredient ->
            val isSelected = selectedIds.contains(ingredient.id)
            IngredientChipItem(
              ingredient = ingredient,
              isSelected = isSelected,
              onClick = { viewModel.toggleIngredient(ingredient.id) }
            )
          }
        }
      }
    }

    // Bottom Anchored "Tarifleri Göster" Button
    Surface(
      color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
      shadowElevation = 8.dp,
      shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
      modifier = Modifier
        .align(Alignment.BottomCenter)
        .fillMaxWidth()
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Column {
          Text(
            text = "${selectedIds.size} malzeme dolapta",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
            color = if (selectedIds.isEmpty()) MaterialTheme.colorScheme.onSurfaceVariant else DarkGreen
          )
          Text(
            text = if (selectedIds.isEmpty()) "Henüz malzeme seçilmedi" else "$matchingRecipeCount uyumlu tarif",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = if (selectedIds.isEmpty()) MaterialTheme.colorScheme.onSurfaceVariant else DarkGreen
          )
        }

        Button(
          onClick = onShowRecipesClick,
          shape = RoundedCornerShape(16.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = WarmOrange,
            contentColor = Color.White
          ),
          elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
          modifier = Modifier
            .height(52.dp)
            .testTag("show_recipes_button")
        ) {
          Icon(
            imageVector = Icons.Default.RestaurantMenu,
            contentDescription = null,
            modifier = Modifier.size(18.dp)
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "Tarifleri Göster ($matchingRecipeCount)",
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp
          )
        }
      }
    }
  }
}

@Composable
private fun PantryHeader(
  searchQuery: String,
  onSearchChange: (String) -> Unit
) {
  Surface(
    color = MaterialTheme.colorScheme.surface,
    shadowElevation = 2.dp,
    modifier = Modifier.fillMaxWidth()
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
      ) {
        Box(
          contentAlignment = Alignment.Center,
          modifier = Modifier
            .size(38.dp)
            .background(WarmOrangeContainer, CircleShape)
        ) {
          Icon(
            imageVector = Icons.Default.Kitchen,
            contentDescription = null,
            tint = WarmOrange,
            modifier = Modifier.size(22.dp)
          )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Column {
          Text(
            text = "Dolabımda Ne Var?",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
          )
          Text(
            text = "Dolabınızdaki malzemeleri aşağıdan seçin",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      // Clean search box
      OutlinedTextField(
        value = searchQuery,
        onValueChange = onSearchChange,
        placeholder = { Text("Malzeme ara (Örn: Domates, Kıyma, Pırasa...)") },
        leadingIcon = {
          Icon(
            imageVector = Icons.Default.Search,
            contentDescription = "Ara",
            tint = MaterialTheme.colorScheme.onSurfaceVariant
          )
        },
        trailingIcon = {
          if (searchQuery.isNotEmpty()) {
            IconButton(onClick = { onSearchChange("") }) {
              Icon(Icons.Default.Clear, contentDescription = "Temizle")
            }
          }
        },
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
          focusedBorderColor = WarmOrange,
          unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
          focusedContainerColor = MaterialTheme.colorScheme.surface,
          unfocusedContainerColor = MaterialTheme.colorScheme.surface
        ),
        modifier = Modifier
          .fillMaxWidth()
          .height(50.dp)
          .testTag("pantry_search_input")
      )
    }
  }
}

@Composable
private fun AiChefCard(advice: String) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = DarkGreenContainer.copy(alpha = 0.5f)),
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 16.dp, vertical = 6.dp)
  ) {
    Row(
      modifier = Modifier.padding(12.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
          .size(32.dp)
          .background(DarkGreen, CircleShape)
      ) {
        Icon(
          imageVector = Icons.Default.AutoAwesome,
          contentDescription = null,
          tint = Color.White,
          modifier = Modifier.size(16.dp)
        )
      }
      Spacer(modifier = Modifier.width(10.dp))
      Text(
        text = advice,
        style = MaterialTheme.typography.bodySmall,
        color = DarkGreen,
        lineHeight = 18.sp,
        modifier = Modifier.weight(1f)
      )
    }
  }
}

@Composable
private fun InFridgeStrip(
  ingredients: List<Ingredient>,
  onRemove: (Ingredient) -> Unit,
  onClearAll: () -> Unit
) {
  Surface(
    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
    modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 4.dp)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 8.dp)
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp)
      ) {
        Text(
          text = "Dolabınızdaki Malzemeler (${ingredients.size})",
          style = MaterialTheme.typography.labelMedium,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface
        )

        if (ingredients.isNotEmpty()) {
          Surface(
            shape = RoundedCornerShape(10.dp),
            color = Color(0xFFFFEBEE),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFEF5350)),
            modifier = Modifier
              .clickable { onClearAll() }
              .testTag("clear_all_ingredients_btn")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
            ) {
              Icon(
                imageVector = Icons.Default.Close,
                contentDescription = null,
                tint = Color(0xFFD32F2F),
                modifier = Modifier.size(14.dp)
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "Tümünü Temizle",
                fontSize = 12.sp,
                color = Color(0xFFD32F2F),
                fontWeight = FontWeight.Bold
              )
            }
          }
        }
      }

      if (ingredients.isEmpty()) {
        Text(
          text = "Dolabınızda henüz malzeme yok. Aşağıdaki malzemelere dokunarak dolabınızı doldurun!",
          style = MaterialTheme.typography.bodyMedium,
          fontWeight = FontWeight.Medium,
          color = MaterialTheme.colorScheme.onSurface,
          modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
        )
      } else {
        LazyRow(
          contentPadding = PaddingValues(horizontal = 16.dp),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp)
        ) {
          items(ingredients, key = { it.id }) { ingredient ->
            Surface(
              shape = RoundedCornerShape(12.dp),
              color = WarmOrangeContainer,
              border = androidx.compose.foundation.BorderStroke(1.dp, WarmOrange.copy(alpha = 0.3f)),
              modifier = Modifier.height(34.dp)
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(start = 10.dp, end = 4.dp)
              ) {
                Text(
                  text = "${ingredient.emoji} ${ingredient.name}",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.SemiBold,
                  color = WarmOrange
                )
                Spacer(modifier = Modifier.width(4.dp))
                IconButton(
                  onClick = { onRemove(ingredient) },
                  modifier = Modifier.size(24.dp).testTag("remove_${ingredient.id}")
                ) {
                  Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "${ingredient.name} çıkar",
                    tint = WarmOrange,
                    modifier = Modifier.size(14.dp)
                  )
                }
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun CategorySelectorRow(
  selectedCategory: IngredientCategory?,
  onSelectCategory: (IngredientCategory?) -> Unit
) {
  LazyRow(
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    modifier = Modifier.fillMaxWidth()
  ) {
    item {
      FilterChip(
        selected = selectedCategory == null,
        onClick = { onSelectCategory(null) },
        label = { Text("Tümü", fontWeight = FontWeight.SemiBold) },
        shape = RoundedCornerShape(12.dp),
        colors = FilterChipDefaults.filterChipColors(
          selectedContainerColor = DarkGreen,
          selectedLabelColor = Color.White
        ),
        modifier = Modifier.testTag("category_all")
      )
    }

    items(IngredientCategory.entries.toTypedArray()) { category ->
      val isSelected = selectedCategory == category
      FilterChip(
        selected = isSelected,
        onClick = { onSelectCategory(if (isSelected) null else category) },
        label = { Text("${category.icon} ${category.title}") },
        shape = RoundedCornerShape(12.dp),
        colors = FilterChipDefaults.filterChipColors(
          selectedContainerColor = DarkGreen,
          selectedLabelColor = Color.White
        ),
        modifier = Modifier.testTag("category_${category.name}")
      )
    }
  }
}

@Composable
private fun IngredientChipItem(
  ingredient: Ingredient,
  isSelected: Boolean,
  onClick: () -> Unit
) {
  Surface(
    shape = RoundedCornerShape(14.dp),
    color = if (isSelected) WarmOrange else MaterialTheme.colorScheme.surface,
    shadowElevation = if (isSelected) 3.dp else 1.dp,
    border = androidx.compose.foundation.BorderStroke(
      width = 1.dp,
      color = if (isSelected) WarmOrange else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
    ),
    modifier = Modifier
      .clip(RoundedCornerShape(14.dp))
      .clickable { onClick() }
      .testTag("ingredient_chip_${ingredient.id}")
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
    ) {
      Text(text = ingredient.emoji, fontSize = 16.sp)
      Spacer(modifier = Modifier.width(8.dp))
      Text(
        text = ingredient.name,
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
        color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
      )
      if (isSelected) {
        Spacer(modifier = Modifier.width(6.dp))
        Icon(
          imageVector = Icons.Default.Check,
          contentDescription = null,
          tint = Color.White,
          modifier = Modifier.size(15.dp)
        )
      }
    }
  }
}
