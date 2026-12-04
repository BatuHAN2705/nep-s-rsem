package com.example.data

enum class IngredientCategory(val title: String, val icon: String) {
  SEBZE("Sebze & Yeşillik", "🥬"),
  ET_TAVUK("Et, Tavuk & Balık", "🥩"),
  SUT_URUNLERI("Süt & Kahvaltılık", "🧀"),
  BAKLIYAT("Bakliyat & Tahıl", "🌾"),
  BAHARAT_SOS("Baharat & Sos", "🧂"),
  DIGER("Temel Gıda & Kuruyemiş", "🥫")
}

data class Ingredient(
  val id: String,
  val name: String,
  val category: IngredientCategory,
  val emoji: String,
  val defaultUnit: String = "adet"
)

data class RecipeIngredient(
  val ingredientId: String,
  val name: String,
  val amount: String,
  val isOptional: Boolean = false,
  val category: IngredientCategory = IngredientCategory.SEBZE
)

data class Recipe(
  val id: String,
  val title: String,
  val description: String,
  val prepTimeMinutes: Int,
  val cookTimeMinutes: Int,
  val difficulty: String, // Kolay, Orta, Zor
  val defaultServings: Int = 4,
  val caloriesPerServing: Int,
  val tags: List<String>,
  val imageRes: Int = 0,
  val imageUrl: String = "",
  val imageSearchQuery: String = "",
  val wikiTitle: String = "",
  val enWikiTitle: String = "",
  val emoji: String = "🍽️",
  val ingredients: List<RecipeIngredient>,
  val steps: List<String>,
  val chefTip: String,
  val aiChefInsight: String = ""
)

data class RecipeMatch(
  val recipe: Recipe,
  val matchedIngredients: List<RecipeIngredient>,
  val missingIngredients: List<RecipeIngredient>,
  val matchPercentage: Int,
  val aiSuggestion: String = ""
)

data class WeeklyDayPlan(
  val dayIndex: Int,
  val dayName: String,
  val dateLabel: String,
  val lunchRecipeId: String?,
  val dinnerRecipeId: String?
)

data class WeeklyNeededItem(
  val id: String,
  val name: String,
  val category: String,
  val amount: String,
  val recipeTitle: String,
  val isChecked: Boolean = false
)

data class UserSettings(
  val dietaryPreferences: Set<String> = emptySet(),
  val isBudgetFriendly: Boolean = true,
  val aiAssistanceEnabled: Boolean = true
)

enum class ScreenTab(val title: String) {
  PANTRY("Dolabım"),
  RECIPES("Tarifler"),
  WEEKLY_PLAN("Haftalık Menü"),
  FAVORITES("Favoriler"),
  PROFILE("Profil")
}
