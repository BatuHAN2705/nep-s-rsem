package com.example.data

object SampleData {
  val allIngredients = IngredientsData.list

  val allRecipes = (
    RecipeDatabasePart1.list +
      RecipeDatabasePart2.list +
      RecipeDatabasePart3.list +
      RecipeDatabasePart4.list
    ).map { recipe ->
    val verifiedUrl = VerifiedRecipeImages.urls[recipe.id].orEmpty()
    if (verifiedUrl.isNotBlank()) recipe.copy(imageUrl = verifiedUrl) else recipe
  }

  val initialWeeklyPlan = listOf(
    WeeklyDayPlan(0, "Pazartesi", "Bugün", "mercimek_corbasi", "karniyarik"),
    WeeklyDayPlan(1, "Salı", "Yarın", "yayla_corbasi", "anne_koftesi"),
    WeeklyDayPlan(2, "Çarşamba", "8 Eki", "menemen", "hunkar_begendi"),
    WeeklyDayPlan(3, "Perşembe", "9 Eki", "ezogelin_corbasi", "zeytinyagli_taze_fasulye"),
    WeeklyDayPlan(4, "Cuma", "10 Eki", "sigara_boregi", "tavuk_but_patates"),
    WeeklyDayPlan(5, "Cumartesi", "11 Eki", "antakya_kisiri", "kremali_mantar_tavuk"),
    WeeklyDayPlan(6, "Pazar", "12 Eki", "menemen", "kuru_fasulye")
  )
}
