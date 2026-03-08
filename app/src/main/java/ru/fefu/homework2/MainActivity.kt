package ru.fefu.homework2


import android.health.connect.datatypes.ExerciseRoute
import android.os.Bundle
import android.os.Trace
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.util.trace
import androidx.lifecycle.ViewModel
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
                        composable(Traces.Home.route) {WelcomeScreen(nav)}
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
}

