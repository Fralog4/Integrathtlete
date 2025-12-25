package com.app.integrathlete.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.app.integrathlete.model.Supplement
import com.app.integrathlete.model.UserProfileViewModel
import androidx.compose.ui.res.stringResource
import com.app.integrathlete.R

import com.app.integrathlete.model.SupplementViewModel

@Composable
fun SupplementSuggestionsScreen(
    onItemClick: (Supplement) -> Unit,
    userViewModel: UserProfileViewModel = hiltViewModel(),
    supplementViewModel: SupplementViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val userPrefs by userViewModel.userPrefs.collectAsState()
    val userSport = userPrefs.sport

    // Load suggestions directly from ViewModel logic based on sport
    val suggestedSupplements by supplementViewModel.getSuggestions(userSport).collectAsState(initial = emptyList())

    if (userPrefs.sport.isBlank()) {
        Box(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(stringResource(R.string.suggestions_missing_profile))
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = stringResource(R.string.suggestions_title, userSport),
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (suggestedSupplements.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(stringResource(R.string.suggestions_empty, userSport))
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(suggestedSupplements) { supplement ->
                    ElevatedCard(
                        onClick = { onItemClick(supplement) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = supplement.name, style = MaterialTheme.typography.titleMedium)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = supplement.description, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}
