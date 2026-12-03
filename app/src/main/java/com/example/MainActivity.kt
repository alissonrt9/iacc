package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.local.AppDatabase
import com.example.data.repository.StudyRepository
import com.example.ui.ContabCardsApp
import com.example.ui.StudyViewModel
import com.example.ui.theme.ContabCardsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getInstance(applicationContext)
        val repository = StudyRepository(database.studyDao())

        setContent {
            val viewModel: StudyViewModel = viewModel(
                factory = StudyViewModel.Factory(repository)
            )
            val darkOverride by viewModel.darkThemeOverride.collectAsStateWithLifecycle()
            val effectiveDarkTheme = darkOverride ?: isSystemInDarkTheme()

            LaunchedEffect(effectiveDarkTheme) {
                val barStyle = if (effectiveDarkTheme) {
                    SystemBarStyle.dark(AndroidColor.TRANSPARENT)
                } else {
                    SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
                }
                enableEdgeToEdge(
                    statusBarStyle = barStyle,
                    navigationBarStyle = barStyle
                )
            }

            ContabCardsTheme(darkTheme = effectiveDarkTheme) {
                ContabCardsApp(
                    viewModel = viewModel,
                    isDarkTheme = effectiveDarkTheme
                )
            }
        }
    }
}
