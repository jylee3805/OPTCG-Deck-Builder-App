package com.example.optcgtracker


import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.EaseOutBack
import androidx.compose.animation.core.tween
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.optcgtracker.pages.CollectionPage
import com.example.optcgtracker.pages.DecksPage
import com.example.optcgtracker.pages.HomePage
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.optcgtracker.pages.CardInfo
import com.example.optcgtracker.pages.DeckCreation
import com.example.optcgtracker.pages.DeckCreationViewModel
import com.example.optcgtracker.pages.Search
import com.example.optcgtracker.pages.TCGCardsViewModel


enum class Screens{
    Decks,
    HomePage,
    Collection,
}
class NavItem(var label: String, var icon: ImageVector)

@Composable
fun MainScreen(
    windowSize: WindowWidthSizeClass,
    navController: NavHostController = rememberNavController()
){

    val navItemList = listOf(
        NavItem("Decks", Icons.Default.Build),
        NavItem("HomePage", Icons.Default.Home),
        NavItem("Collection", Icons.Default.List),
    )

    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentDestination = currentBackStack?.destination?.route


    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (currentDestination in listOf("Decks", "Collection","HomePage")) {
                NavigationBar {
                    navItemList.forEachIndexed{_, navItem ->
                        NavigationBarItem(
                            selected = currentDestination == navItem.label,
                            onClick = {
                                navController.navigate(route = navItem.label)
                            },
                            icon = {
                                Icon(imageVector = navItem.icon, contentDescription = "Icon")
                            },
                            label = {
                                Text(text = navItem.label)
                            },
                        )
                    }

                }
            }

        }

    ) { innerPadding ->
        val tcgViewModel: TCGCardsViewModel = viewModel(factory = AppViewModelProvider.Factory)
        val deckViewModel: DeckCreationViewModel = viewModel(factory = AppViewModelProvider.Factory)
        NavHost(
            navController = navController,
            startDestination = Screens.Decks.name,
            modifier = Modifier
                .fillMaxSize(),

        ) {
            composable(
                route = Screens.Decks.name,
                enterTransition = { scaleIn(
                    animationSpec = tween(
                        durationMillis = 100,
                        easing = EaseOutBack // 👈 overshoot "bounce" feel
                    ),
                    initialScale = .95f
                ) },
                exitTransition = { ExitTransition.None},

                ) {
                DecksPage(
                    modifier = Modifier
                        .padding(innerPadding),
                    navController = navController,
                )
            }
            composable(route = "deck_creation/{deck}",
                arguments = listOf(
                    navArgument("deck") { type = NavType.IntType }
                ),
                enterTransition = {  slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Left,
                    animationSpec = tween(300)
                )},
                exitTransition = { ExitTransition.None},
                popExitTransition = { slideOutOfContainer(
                    AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = tween(300)
                )},
                popEnterTransition = { EnterTransition.None}
            )  { backStackEntry ->
                val deckId = backStackEntry.arguments?.getInt("deck") ?: -1
                DeckCreation(
                    deckID = deckId,
                    windowSize = windowSize,
                    viewModel = deckViewModel,
                    navController=navController,
                    modifier = Modifier
                        .padding(top = innerPadding.calculateTopPadding() - 18.dp),
                )
            }
            composable(
                route = Screens.HomePage.name,
                enterTransition = { scaleIn(
                    animationSpec = tween(
                        durationMillis = 100,
                        easing = EaseOutBack // 👈 overshoot "bounce" feel
                    ),
                    initialScale = .95f
                ) },
                exitTransition = { ExitTransition.None},
            ) {
                HomePage(
                    onButtonClicked = {
                        navController.navigate("search/view")
                    },

                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                )
            }
            composable(
                route = Screens.Collection.name,
                enterTransition = {  EnterTransition.None },
                exitTransition = { ExitTransition.None},
            ) {
                CollectionPage(
                    modifier = Modifier
                )
            }
            composable(
                route = "search/{mode}",
                arguments = listOf(
                    navArgument("mode") { type = NavType.StringType }
                ),
                enterTransition = {
                    scaleIn(
                        animationSpec = tween(
                            durationMillis = 100,
                            easing = EaseOutBack // 👈 overshoot "bounce" feel
                        ),
                        initialScale = .95f
                    )
                },
                exitTransition = {ExitTransition.None},
                popExitTransition = {
                    slideOutOfContainer(
                        AnimatedContentTransitionScope.SlideDirection.Right,
                        animationSpec = tween(300)
                    )
                },
            )  { backStackEntry ->
                val mode = backStackEntry.arguments?.getString("mode") ?: "view"
                Search(
                    mode = mode,
                    navController = navController,
                    deckVM = deckViewModel,
                    modifier = Modifier
                        .padding(top = innerPadding.calculateTopPadding() - 18.dp),
                )
            }
            composable(
                route = "CardInfo/{cardId}",
                arguments = listOf(
                    navArgument("cardId") { type = NavType.StringType}
                ),
                enterTransition = {
                    scaleIn(
                        animationSpec = tween(
                            durationMillis = 100,
                            easing = EaseOutBack // 👈 overshoot "bounce" feel
                        ),
                        initialScale = .95f
                    )
                },
                exitTransition = {
                    slideOutOfContainer(
                        AnimatedContentTransitionScope.SlideDirection.Right,
                        animationSpec = tween(300)
                    )
                }
            ) {backStackEntry ->
                val cardID = backStackEntry.arguments?.getString("cardId") ?: ""
                CardInfo(
                    cardId = cardID,
                    windowSize = windowSize,
                    onButtonClicked = {
                        navController.popBackStack()
                    },
                    modifier = Modifier
                        .padding(top = innerPadding.calculateTopPadding() - 15.dp),
                )
            }

        }

    }

}


