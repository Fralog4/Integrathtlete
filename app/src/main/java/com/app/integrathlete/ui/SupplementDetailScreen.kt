package com.app.integrathlete.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.app.integrathlete.R
import com.app.integrathlete.model.Product
import com.app.integrathlete.model.Supplement
import com.app.integrathlete.model.SupplementViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SupplementDetailScreen(
    supplement: Supplement,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val sortedProducts = supplement.getSortedProducts()

    LazyColumn(
        modifier = modifier.fillMaxSize()
    ) {
        item {
            AsyncImage(
                model = supplement.imageUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                error = rememberVectorPainter(Icons.Filled.HealthAndSafety),
                placeholder = rememberVectorPainter(Icons.Filled.HealthAndSafety)
            )
            
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = supplement.name,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
    
                Text(
                    text = supplement.description,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = stringResource(R.string.detail_available_forms),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))

                supplement.forms.forEach { form ->
                    Text(
                        text = "${form.name} (${form.quality})",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = stringResource(R.string.detail_scientific_studies),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))

                supplement.studies.forEach { study ->
                    Text(
                        text = study.title,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            textDecoration = TextDecoration.Underline
                        ),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.clickable {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(study.link))
                            context.startActivity(intent)
                        }
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = stringResource(R.string.detail_recommended_for),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    supplement.sports.forEach { sport ->
                        AssistChip(
                            onClick = {},
                            label = {
                                Text(
                                    text = sport,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            },
                            colors = AssistChipDefaults.assistChipColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = stringResource(R.string.detail_recommended_products),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        items(sortedProducts) { product ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                elevation = CardDefaults.cardElevation(2.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .clickable {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(product.link))
                            context.startActivity(intent)
                        }) {
                    Text(
                        text = "${product.brand} - ${product.form}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.detail_price, product.price),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun SupplementDetailRoute(
    supplementId: Int,
    onBackClick: () -> Unit,
    viewModel: SupplementViewModel = androidx.hilt.navigation.compose.hiltViewModel()
) {
    val supplementState = viewModel.getSupplement(supplementId).collectAsState(initial = null)
    val supplement = supplementState.value

    if (supplement != null) {
         SupplementDetailScreenWithTopBar(
            supplement = supplement,
            onBackClick = onBackClick,
            viewModel = viewModel
        )
    } else {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
            CircularProgressIndicator()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupplementDetailScreenWithTopBar(
    supplement: Supplement,
    onBackClick: () -> Unit,
    viewModel: SupplementViewModel
) {
    val favorites by viewModel.favorites.collectAsState()
    val isFavorite = favorites.any { it.id == supplement.id } 

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(supplement.name) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.toggleFavorite(supplement) }) {
                        val scale by animateFloatAsState(
                            targetValue = if (isFavorite) 1.2f else 1.0f,
                            animationSpec = spring(
                                dampingRatio = Spring.DampingRatioMediumBouncy,
                                stiffness = Spring.StiffnessLow
                            ),
                            label = "FavoriteScale"
                        )

                        Icon(
                            imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = if (isFavorite) "Rimuovi dai preferiti" else "Aggiungi ai preferiti",
                            tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.scale(scale)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        SupplementDetailScreen(
            supplement = supplement,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

private fun Supplement.getSortedProducts(): List<Product> {
    val highQualityForms = forms.filter { it.quality.equals("high", ignoreCase = true) }.map { it.name }
    val mediumQualityForms = forms.filter { it.quality.equals("medium", ignoreCase = true) }.map { it.name }

    return products.sortedWith(
        compareByDescending<Product> { product ->
            when (product.form) {
                in highQualityForms -> 2
                in mediumQualityForms -> 1
                else -> 0
            }
        }.thenBy { it.price }
    )
}