package com.app.integrathlete.ui.profile

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.app.integrathlete.model.UserProfileViewModel
import com.app.integrathlete.R
import androidx.compose.ui.res.stringResource

@Composable
fun UserProfileScreen(
    onFinish: () -> Unit
) {
    val context = LocalContext.current
    val viewModel: UserProfileViewModel = hiltViewModel()

    val userPrefs by viewModel.userPrefs.collectAsState()

    // Stato locale per i campi di input
    var sport by remember { mutableStateOf(userPrefs.sport) }
    var frequency by remember { mutableStateOf(userPrefs.frequency.toString()) }
    var weight by remember { mutableStateOf(userPrefs.weightKg.toString()) }
    var height by remember { mutableStateOf(userPrefs.heightCm.toString()) }

    LaunchedEffect(userPrefs) {
        sport = userPrefs.sport
        frequency = userPrefs.frequency.toString()
        weight = userPrefs.weightKg.toString()
        height = userPrefs.heightCm.toString()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.profile_title),
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = sport,
            onValueChange = { sport = it },
            label = { Text(stringResource(R.string.profile_sport)) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = frequency,
            onValueChange = { frequency = it },
            label = { Text(stringResource(R.string.profile_frequency)) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = weight,
            onValueChange = { weight = it },
            label = { Text(stringResource(R.string.profile_weight)) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = height,
            onValueChange = { height = it },
            label = { Text(stringResource(R.string.profile_height)) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = stringResource(R.string.profile_theme), // "Tema" - Note: I need to add this to strings.xml
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            val themes = listOf(
                stringResource(R.string.theme_system) to com.app.integrathlete.UserPreferences.ThemeMode.SYSTEM,
                stringResource(R.string.theme_light) to com.app.integrathlete.UserPreferences.ThemeMode.LIGHT,
                stringResource(R.string.theme_dark) to com.app.integrathlete.UserPreferences.ThemeMode.DARK
            )
            
            themes.forEach { (label, mode) ->
                 FilterChip(
                    selected = userPrefs.themeMode == mode,
                    onClick = { viewModel.updateThemeMode(mode) },
                    label = { Text(label) }
                 )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(R.string.settings_language),
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            val languages = listOf(
                stringResource(R.string.language_system) to com.app.integrathlete.UserPreferences.Language.LANG_SYSTEM,
                stringResource(R.string.language_italian) to com.app.integrathlete.UserPreferences.Language.ITALIAN,
                stringResource(R.string.language_english) to com.app.integrathlete.UserPreferences.Language.ENGLISH
            )

            languages.forEach { (label, lang) ->
                FilterChip(
                    selected = userPrefs.language == lang,
                    onClick = { viewModel.updateLanguage(lang) },
                    label = { Text(label) }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val freq = frequency.toIntOrNull() ?: 0
                val w = weight.toFloatOrNull() ?: 0f
                val h = height.toIntOrNull() ?: 0

                viewModel.updateUserPreferences(sport, freq, w, h)
                onFinish()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.profile_save))
        }
    }
}