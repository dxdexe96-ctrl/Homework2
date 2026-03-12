package ru.fefu.homework2


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ru.fefu.homework2.ui.theme.Homework2Theme




class MainActivity : ComponentActivity() {
    val viewModel = AppVievModel()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Homework2Theme {
                val nav = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        modifier = Modifier.padding(innerPadding),
                        navController = nav,
                        startDestination = Traces.Home.route
                    )
                    {
                        composable(Traces.History.route) {
                            HistoryScreen(nav, viewModel)
                        }
                        composable(Traces.Home.route) {WelcomeScreen(nav, viewModel)}
                        composable(Traces.Input.route) {OrderScreen(nav,viewModel)}
                        composable(
                            Traces.Result("{id}").route, arguments = listOf(
                                navArgument("id")
                                {
                                    type = NavType.StringType
                                })
                        )
                        {
                            val calcId = it.arguments?.getString("id")!!
                            RecipeScreen(nav, calcId.toInt(), viewModel)
                        }
                    }
                }
            }
        }
    }
}



sealed class Traces(val route: String) {
    object Home : Traces("home")
    object Input : Traces("megainput")
    class Result(id: String) : Traces("result/${id}")
    object History : Traces("history")
}

