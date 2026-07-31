package com.example.calculadoraimc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.calculadoraimc.ui.theme.CalculadoraIMCTheme
// telas
import com.example.calculadoraimc.screens.*


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculadoraIMCTheme() {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = "menu",
                        // para fazer as animações de mudança de tela
                        enterTransition = { EnterTransition.None },
                        exitTransition = { ExitTransition.None }
                    ){
                        composable(
                            route = "login",
                            enterTransition = {
                                slideIntoContainer(
                                    towards = AnimatedContentTransitionScope.SlideDirection.Start,
                                    animationSpec = tween(400)
                                ) +
                                        fadeIn(animationSpec = tween(400))
                            },
                            exitTransition = {
                                slideOutOfContainer(
                                    towards = AnimatedContentTransitionScope.SlideDirection.End,
                                    animationSpec = tween(400)
                                )
                            }
                        ){
                            LoginScreen(navController)
                        }
                        composable(route = "menu") { MenuScreen(navController) }
                        // "it" é o objeto que esse compasable(route) retorna é do tipo
                        // NavBackStackEntry
                        composable(
                            route = "perfil/{nome}/{idade}",
                            enterTransition = {
                                slideIntoContainer(
                                    towards = AnimatedContentTransitionScope.SlideDirection.Down,
                                    animationSpec = tween(400)
                                )
                            },
                            exitTransition = {
                                slideOutOfContainer(
                                    towards = AnimatedContentTransitionScope.SlideDirection.End,
                                    animationSpec = tween(400)
                                )
                            },
                            arguments = listOf(
                                navArgument(name = "nome") {
                                    type = NavType.StringType
                                },
                                navArgument(name = "idade") {
                                    type = NavType.IntType
                                }
                            ),
                        ){
                            // esse "?" significa que autoriza receber valores nulos.
                            val nome = it.arguments?.getString("nome")
                            val idade = it.arguments?.getInt("idade")
                            // "!!" também significa autorizar passar valores nulos.
                            // lembrando que se for passados valores nulos quebra a
                            // aplicação, ela para a execução
                            PerfilScreen(navController, nome!!, idade!!)
                        }
                        composable(
                            route = "pedidos?numero={numero}",
                            arguments = listOf(navArgument(name = "numero") {
                                defaultValue = "sem número de pedido"
                            }),
                            enterTransition = {
                                slideIntoContainer(
                                    towards = AnimatedContentTransitionScope.SlideDirection.Up,
                                    animationSpec = tween(400)
                                )
                            },
                            exitTransition = {
                                slideOutOfContainer(
                                    towards = AnimatedContentTransitionScope.SlideDirection.End,
                                    animationSpec = tween(400)
                                )
                            }
                        ) {
                            PedidosScreen(navController, it.arguments?.getString("numero")!!)

                        }
                        composable (
                            route = "calculadora"
                        ) {
                            CalculadoraScreen(navController)
                        }

                        // exemplo de armazenamento usando kotlin
                        composable (
                            route = "registros"
                        ) {
                            RegistrosScreen(navController)
                        }
                    }
                }
            }
        }
    }
}
