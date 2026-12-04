package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Kitchen
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Kitchen
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.RestaurantMenu
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.Recipe
import com.example.data.ScreenTab
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.PantryScreen
import com.example.ui.screens.ProfileFavoritesScreen
import com.example.ui.screens.RecipeDetailScreen
import com.example.ui.screens.RecipeResultsScreen
import com.example.ui.screens.WeeklyPlanScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.DarkGreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.WarmOrange
import com.example.ui.theme.WarmOrangeContainer
import com.example.viewmodel.AppViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        MainAppContent()
      }
    }
  }
}

private data class NavItemData(
  val tab: ScreenTab,
  val label: String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val tag: String
)

@Composable
fun MainAppContent(appViewModel: AppViewModel = viewModel()) {
  val isWelcomeDismissed by appViewModel.isWelcomeDismissed.collectAsState()
  val activeTab by appViewModel.activeTab.collectAsState()
  val selectedRecipeDetail by appViewModel.selectedRecipeForDetail.collectAsState()
  val userMessage by appViewModel.userMessage.collectAsState()
  val selectedIngredientCount by appViewModel.selectedIngredientIds.collectAsState()
  val favoriteRecipeIds by appViewModel.favoriteRecipeIds.collectAsState()

  val snackbarHostState = remember { SnackbarHostState() }

  LaunchedEffect(userMessage) {
    userMessage?.let {
      snackbarHostState.showSnackbar(it)
      appViewModel.clearUserMessage()
    }
  }

  // 5 Active Tabs: Dolabım, Tarifler, Haftalık Menü, Favoriler, Profil
  val navItems = listOf(
    NavItemData(ScreenTab.PANTRY, "Dolabım", Icons.Default.Kitchen, Icons.Outlined.Kitchen, "nav_pantry"),
    NavItemData(ScreenTab.RECIPES, "Tarifler", Icons.Default.RestaurantMenu, Icons.Outlined.RestaurantMenu, "nav_recipes"),
    NavItemData(ScreenTab.WEEKLY_PLAN, "Menü", Icons.Default.CalendarMonth, Icons.Outlined.CalendarMonth, "nav_menu"),
    NavItemData(ScreenTab.FAVORITES, "Favoriler", Icons.Default.Favorite, Icons.Outlined.FavoriteBorder, "nav_favorites"),
    NavItemData(ScreenTab.PROFILE, "Profil", Icons.Default.Person, Icons.Outlined.Person, "nav_profile")
  )

  if (!isWelcomeDismissed) {
    WelcomeScreen(
      onStartClick = { appViewModel.dismissWelcome() },
      modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()
    )
  } else if (selectedRecipeDetail != null) {
    RecipeDetailScreen(
      recipe = selectedRecipeDetail!!,
      viewModel = appViewModel,
      onBackClick = { appViewModel.closeRecipeDetail() },
      modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()
    )
  } else {
    Scaffold(
      modifier = Modifier.fillMaxSize().statusBarsPadding(),
      snackbarHost = { SnackbarHost(snackbarHostState) },
      bottomBar = {
        NavigationBar(
          containerColor = MaterialTheme.colorScheme.surface,
          tonalElevation = 8.dp,
          windowInsets = NavigationBarDefaults.windowInsets,
          modifier = Modifier.testTag("bottom_nav_bar")
        ) {
          navItems.forEach { item ->
            val isSelected = activeTab == item.tab

            NavigationBarItem(
              selected = isSelected,
              onClick = { appViewModel.setTab(item.tab) },
              icon = {
                if (item.tab == ScreenTab.PANTRY && selectedIngredientCount.isNotEmpty()) {
                  BadgedBox(
                    badge = {
                      Badge(
                        containerColor = DarkGreen,
                        contentColor = Color.White
                      ) {
                        Text("${selectedIngredientCount.size}")
                      }
                    }
                  ) {
                    Icon(
                      imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                      contentDescription = item.label,
                      modifier = Modifier.size(24.dp)
                    )
                  }
                } else if (item.tab == ScreenTab.FAVORITES && favoriteRecipeIds.isNotEmpty()) {
                  BadgedBox(
                    badge = {
                      Badge(
                        containerColor = WarmOrange,
                        contentColor = Color.White
                      ) {
                        Text("${favoriteRecipeIds.size}")
                      }
                    }
                  ) {
                    Icon(
                      imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                      contentDescription = item.label,
                      modifier = Modifier.size(24.dp)
                    )
                  }
                } else {
                  Icon(
                    imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                    contentDescription = item.label,
                    modifier = Modifier.size(24.dp)
                  )
                }
              },
              label = {
                Text(
                  text = item.label,
                  fontSize = 11.sp,
                  fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                )
              },
              colors = NavigationBarItemDefaults.colors(
                selectedIconColor = WarmOrange,
                selectedTextColor = WarmOrange,
                indicatorColor = WarmOrangeContainer,
                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
              ),
              modifier = Modifier.testTag(item.tag)
            )
          }
        }
      }
    ) { innerPadding ->
      Box(
        modifier = Modifier
          .fillMaxSize()
          .padding(innerPadding)
      ) {
        Crossfade(
          targetState = activeTab,
          label = "TabCrossfade"
        ) { tab ->
          when (tab) {
            ScreenTab.PANTRY -> {
              PantryScreen(
                viewModel = appViewModel,
                onShowRecipesClick = { appViewModel.setTab(ScreenTab.RECIPES) },
                modifier = Modifier.fillMaxSize()
              )
            }
            ScreenTab.RECIPES -> {
              RecipeResultsScreen(
                viewModel = appViewModel,
                onRecipeClick = { recipe: Recipe -> appViewModel.openRecipeDetail(recipe) },
                modifier = Modifier.fillMaxSize()
              )
            }
            ScreenTab.WEEKLY_PLAN -> {
              WeeklyPlanScreen(
                viewModel = appViewModel,
                onRecipeClick = { recipe: Recipe -> appViewModel.openRecipeDetail(recipe) },
                modifier = Modifier.fillMaxSize()
              )
            }
            ScreenTab.FAVORITES -> {
              FavoritesScreen(
                viewModel = appViewModel,
                onRecipeClick = { recipe: Recipe -> appViewModel.openRecipeDetail(recipe) },
                onExploreRecipesClick = { appViewModel.setTab(ScreenTab.RECIPES) },
                modifier = Modifier.fillMaxSize()
              )
            }
            ScreenTab.PROFILE -> {
              val context = androidx.compose.ui.platform.LocalContext.current
              ProfileFavoritesScreen(
                viewModel = appViewModel,
                onCloseAppClick = { (context as? android.app.Activity)?.finishAffinity() },
                modifier = Modifier.fillMaxSize()
              )
            }
          }
        }
      }
    }
  }
}
