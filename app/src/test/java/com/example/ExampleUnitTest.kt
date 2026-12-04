package com.example

import com.example.data.IngredientCategory
import com.example.data.SampleData
import com.example.viewmodel.AppViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

  @Test
  fun testInitialCounts_startAtZero() {
    val viewModel = AppViewModel()
    // Initial state must be 0 ingredients and 0 favorites as requested
    assertEquals(0, viewModel.selectedIngredientIds.value.size)
    assertEquals(0, viewModel.favoriteRecipeIds.value.size)
  }

  @Test
  fun testExpandedIngredientAndRecipeCounts() {
    // Expanded proportionally to 200 ingredients and 100 recipes
    assertEquals(200, SampleData.allIngredients.size)
    assertEquals(100, SampleData.allRecipes.size)
    assertEquals(200, SampleData.allIngredients.map { it.id }.distinct().size)
    assertEquals(100, SampleData.allRecipes.map { it.id }.distinct().size)
  }

  @Test
  fun testAllRecipeIngredientsExistInPantryAndHaveUniqueImageQueries() {
    val ingredientIds = SampleData.allIngredients.map { it.id }.toSet()
    val recipes = SampleData.allRecipes

    recipes.forEach { recipe ->
      assertTrue("Recipe ${recipe.id} must have an imageSearchQuery", recipe.imageSearchQuery.isNotBlank())
      assertTrue(
        "Recipe ${recipe.id} must have a verified https imageUrl",
        recipe.imageUrl.startsWith("https://")
      )
      recipe.ingredients.forEach { recipeIngredient ->
        assertTrue(
          "Ingredient '${recipeIngredient.ingredientId}' in recipe '${recipe.id}' is missing from IngredientsData",
          ingredientIds.contains(recipeIngredient.ingredientId)
        )
      }
    }

    assertEquals(
      "Every recipe must have a distinct imageSearchQuery",
      recipes.size,
      recipes.map { it.imageSearchQuery }.distinct().size
    )
    assertEquals(
      "Every recipe must have a distinct verified imageUrl",
      recipes.size,
      recipes.map { it.imageUrl }.distinct().size
    )
  }

  @Test
  fun testRecipeDatabase_containsRichTurkishRecipes() {
    val recipes = SampleData.allRecipes
    val expectedIds = listOf(
      "menemen", "karniyarik", "hunkar_begendi", "anne_koftesi",
      "yayla_corbasi", "ezogelin_corbasi", "zeytinyagli_sarma", "imam_bayildi",
      "mercimek_koftesi", "kayseri_mantisi", "tepsi_boregi", "pacanga_boregi",
      "tarhana_corbasi", "adana_kebap", "iskender_kebap", "lahmacun",
      "fistikli_baklava", "hatay_kunefe", "hamsi_tava", "icli_kofte"
    )
    expectedIds.forEach { id ->
      assertTrue("Missing expected recipe: $id", recipes.any { it.id == id })
    }
  }

  @Test
  fun testIngredientMatchingAndSmartSorting() {
    val viewModel = AppViewModel()

    // 1. When 0 ingredients selected, list has 100 recipes
    val initialList = viewModel.getFilteredRecipeMatches()
    assertEquals(100, initialList.size)

    // 2. Select ingredients for Menemen
    viewModel.toggleIngredient("yumurta")
    viewModel.toggleIngredient("domates")
    viewModel.toggleIngredient("biber")
    viewModel.toggleIngredient("zeytinyagi")
    viewModel.toggleIngredient("tuz")
    viewModel.toggleIngredient("tereyagi")
    viewModel.toggleIngredient("pul_biber")

    val sortedList = viewModel.getFilteredRecipeMatches()
    // The top recipe should have the least missing ingredients
    val topMatch = sortedList.first()
    assertEquals("menemen", topMatch.recipe.id)
    assertEquals(0, topMatch.missingIngredients.size)
    assertEquals(100, topMatch.matchPercentage)
  }

  @Test
  fun testFavorites_manualHeartToggleSynchronized() {
    val viewModel = AppViewModel()
    assertEquals(0, viewModel.favoriteRecipeIds.value.size)

    viewModel.toggleFavorite("menemen")
    assertEquals(1, viewModel.favoriteRecipeIds.value.size)
    assertTrue(viewModel.favoriteRecipeIds.value.contains("menemen"))

    viewModel.toggleFavorite("menemen")
    assertEquals(0, viewModel.favoriteRecipeIds.value.size)
  }

  @Test
  fun testAddCustomIngredientToPantry() {
    val viewModel = AppViewModel()
    val beforeCount = viewModel.getAllIngredientsList().size
    assertEquals(0, viewModel.selectedIngredientIds.value.size)

    viewModel.addCustomIngredientToPantry("Kuru Biberiye", IngredientCategory.BAHARAT_SOS)
    val afterCount = viewModel.getAllIngredientsList().size

    assertEquals(beforeCount + 1, afterCount)
    assertEquals(1, viewModel.selectedIngredientIds.value.size)
    assertTrue(viewModel.selectedIngredientIds.value.any { it.startsWith("custom_") })
  }

  @Test
  fun testAiAssistanceToggle_updatesSettings() {
    val viewModel = AppViewModel()
    assertTrue(viewModel.userSettings.value.aiAssistanceEnabled)

    viewModel.toggleAiAssistance(false)
    assertFalse(viewModel.userSettings.value.aiAssistanceEnabled)

    viewModel.toggleAiAssistance(true)
    assertTrue(viewModel.userSettings.value.aiAssistanceEnabled)
  }

  @Test
  fun testScaleIngredientAmount_scalesAccurately() {
    val scaledDouble = com.example.ui.screens.scaleIngredientAmount("3 adet", 4, 2)
    assertEquals("6 adet", scaledDouble)

    val scaledHalf = com.example.ui.screens.scaleIngredientAmount("250 gram", 2, 4)
    assertEquals("125 gram", scaledHalf)

    val unchanged = com.example.ui.screens.scaleIngredientAmount("4 adet", 4, 4)
    assertEquals("4 adet", unchanged)
  }
}
