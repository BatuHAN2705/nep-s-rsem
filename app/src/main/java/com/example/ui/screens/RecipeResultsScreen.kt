package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.FilterList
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Recipe
import com.example.ui.components.RecipeCard
import com.example.ui.theme.DarkGreen
import com.example.ui.theme.WarmOrange
import com.example.ui.theme.WarmOrangeContainer
import com.example.viewmodel.AppViewModel

@Composable
fun RecipeResultsScreen(
  viewModel: AppViewModel,
  onRecipeClick: (Recipe) -> Unit,
  modifier: Modifier = Modifier
) {
  val searchQuery by viewModel.recipeSearchQuery.collectAsState()
  val maxTime by viewModel.filterMaxTimeMinutes.collectAsState()
  val difficulty by viewModel.filterDifficulty.collectAsState()
  val tag by viewModel.filterTag.collectAsState()
  val onlyFullMatch by viewModel.filterOnlyFullMatch.collectAsState()
  val favoriteIds by viewModel.favoriteRecipeIds.collectAsState()

  val recipeMatches = viewModel.getFilteredRecipeMatches()
  val totalFound = recipeMatches.size

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .testTag("recipe_results_screen")
  ) {
    // Top Bar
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
          horizontalArrangement = Arrangement.SpaceBetween,
          modifier = Modifier.fillMaxWidth()
        ) {
          Column {
            Text(
              text = "Dolabınıza Uygun Tarifler",
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface
            )
            Text(
              text = "$totalFound lezzetli yemek bulundu",
              style = MaterialTheme.typography.bodySmall,
              color = DarkGreen,
              fontWeight = FontWeight.SemiBold
            )
          }

          if (maxTime != null || difficulty != null || tag != null || onlyFullMatch || searchQuery.isNotEmpty()) {
            TextButton(
              onClick = { viewModel.clearAllFilters() },
              modifier = Modifier.testTag("clear_filters_btn")
            ) {
              Text("Filtreleri Sıfırla", fontSize = 12.sp, color = WarmOrange)
            }
          }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Search Input
        OutlinedTextField(
          value = searchQuery,
          onValueChange = { viewModel.setRecipeSearchQuery(it) },
          placeholder = { Text("Tarif veya malzeme ara...") },
          leadingIcon = {
            Icon(Icons.Default.Search, contentDescription = "Ara", tint = MaterialTheme.colorScheme.onSurfaceVariant)
          },
          trailingIcon = {
            if (searchQuery.isNotEmpty()) {
              IconButton(onClick = { viewModel.setRecipeSearchQuery("") }) {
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
            .testTag("recipe_search_input")
        )
      }
    }

    // Filter Chips Row
    LazyRow(
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      // Full Match Filter
      item {
        FilterChip(
          selected = onlyFullMatch,
          onClick = { viewModel.toggleFilterFullMatch() },
          label = { Text("Tam Eşleşme ✨") },
          shape = RoundedCornerShape(12.dp),
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = DarkGreen,
            selectedLabelColor = Color.White
          ),
          modifier = Modifier.testTag("filter_full_match")
        )
      }

      // Time Filter: < 30 dk
      item {
        FilterChip(
          selected = maxTime == 30,
          onClick = { viewModel.setFilterMaxTime(30) },
          label = { Text("⏱️ Süre < 30 dk") },
          shape = RoundedCornerShape(12.dp),
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = WarmOrange,
            selectedLabelColor = Color.White
          ),
          modifier = Modifier.testTag("filter_time_30")
        )
      }

      // Difficulty Filter: Kolay
      item {
        FilterChip(
          selected = difficulty == "Kolay",
          onClick = { viewModel.setFilterDifficulty("Kolay") },
          label = { Text("🟢 Kolay") },
          shape = RoundedCornerShape(12.dp),
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = WarmOrange,
            selectedLabelColor = Color.White
          ),
          modifier = Modifier.testTag("filter_difficulty_easy")
        )
      }

      // Diet Filters: Vegan
      item {
        FilterChip(
          selected = tag == "Vegan",
          onClick = { viewModel.setFilterTag("Vegan") },
          label = { Text("🌱 Vegan") },
          shape = RoundedCornerShape(12.dp),
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = DarkGreen,
            selectedLabelColor = Color.White
          ),
          modifier = Modifier.testTag("filter_diet_vegan")
        )
      }

      // Diet Filters: Glutensiz
      item {
        FilterChip(
          selected = tag == "Glutensiz",
          onClick = { viewModel.setFilterTag("Glutensiz") },
          label = { Text("🌾 Glutensiz") },
          shape = RoundedCornerShape(12.dp),
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = WarmOrange,
            selectedLabelColor = Color.White
          ),
          modifier = Modifier.testTag("filter_diet_gluten_free")
        )
      }

      // Budget / Ucuz
      item {
        FilterChip(
          selected = tag == "Ekonomik",
          onClick = { viewModel.setFilterTag("Ekonomik") },
          label = { Text("💰 Ucuz & Ekonomik") },
          shape = RoundedCornerShape(12.dp),
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = WarmOrange,
            selectedLabelColor = Color.White
          ),
          modifier = Modifier.testTag("filter_diet_budget")
        )
      }
    }

    // Recipe List
    if (recipeMatches.isEmpty()) {
      EmptyRecipeResults(onClearFilters = { viewModel.clearAllFilters() })
    } else {
      LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 80.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
      ) {
        items(recipeMatches, key = { it.recipe.id }) { match ->
          RecipeCard(
            recipeMatch = match,
            isFavorite = favoriteIds.contains(match.recipe.id),
            onRecipeClick = { onRecipeClick(match.recipe) },
            onFavoriteClick = { viewModel.toggleFavorite(match.recipe.id) }
          )
        }
      }
    }
  }
}

@Composable
private fun EmptyRecipeResults(onClearFilters: () -> Unit) {
  Box(
    contentAlignment = Alignment.Center,
    modifier = Modifier
      .fillMaxSize()
      .padding(32.dp)
  ) {
    Card(
      shape = RoundedCornerShape(24.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(24.dp)
      ) {
        Text(text = "🍳", fontSize = 48.sp)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
          text = "Uyumlu Tarif Bulunamadı",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = "Seçili filtrelerle veya dolaptaki malzemelerle eşleşen yemek bulunamadı. Filtreleri sıfırlayabilir veya birkaç temel malzeme daha ekleyebilirsiniz.",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
          onClick = onClearFilters,
          colors = ButtonDefaults.buttonColors(containerColor = WarmOrange),
          shape = RoundedCornerShape(14.dp)
        ) {
          Text("Filtreleri Temizle", fontWeight = FontWeight.Bold)
        }
      }
    }
  }
}
