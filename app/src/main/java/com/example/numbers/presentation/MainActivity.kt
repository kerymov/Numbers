package com.example.numbers.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.numbers.NumbersApplication
import com.example.numbers.data.repository.FactsRepository
import com.example.numbers.presentation.navigation.NavigationController
import com.example.numbers.presentation.navigation.Route
import com.example.numbers.presentation.ui.theme.NumbersTheme
import com.example.numbers.presentation.viewModels.MainViewModel
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
import kotlin.getValue

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var factsRepository: FactsRepository

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val windowSizeClass = calculateWindowSizeClass(activity = this)

            NumbersTheme {
                NavigationController(
                    windowSizeClass = windowSizeClass,
                    startDestination = Route.MAIN
                )
            }
        }
    }
}
