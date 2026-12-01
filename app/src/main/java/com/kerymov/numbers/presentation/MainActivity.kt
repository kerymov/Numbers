package com.kerymov.numbers.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import com.kerymov.numbers.data.repository.FactsRepository
import com.kerymov.numbers.presentation.navigation.NavigationController
import com.kerymov.numbers.presentation.navigation.Route
import com.kerymov.numbers.presentation.ui.theme.NumbersTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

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
