package com.example.lifecyclenav.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Article(val id: Int, val title: String, val text: String)

private val articles = listOf(
    Article(1, "Activity", "Activity — экран приложения. Система управляет её жизненным циклом: onCreate, onStart, onResume, onPause, onStop, onDestroy."),
    Article(2, "ViewModel", "ViewModel хранит состояние UI и переживает изменения конфигурации, например поворот экрана."),
    Article(3, "Navigation", "Navigation Compose: NavController, NavGraph и NavHost позволяют строить многоэкранные приложения."),
    Article(4, "Window size class", "Классы размера окна Compact, Medium и Expanded помогают адаптировать макет под телефоны, складные устройства и планшеты."),
    Article(5, "LazyColumn", "LazyColumn отрисовывает только видимые элементы списка и поддерживает прокрутку."),
    Article(6, "Material 3", "Material 3 — система дизайна с цветовыми схемами, типографикой и формами.")
)

/** Задание 6: макет зависит от класса ширины окна. */
@Composable
fun AdaptiveScreen(
    widthSizeClass: WindowWidthSizeClass,
    onBack: () -> Unit
) {
    var selectedId by rememberSaveable { mutableIntStateOf(articles.first().id) }
    val selected = articles.first { it.id == selectedId }

    AppScaffold(title = "Адаптивный интерфейс", onBack = onBack) { innerPadding ->
        when (widthSizeClass) {
            WindowWidthSizeClass.Compact -> {
                // Одна колонка: список сверху, детали снизу
                Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                    ArticleList(
                        selectedId = selectedId,
                        onSelect = { selectedId = it },
                        modifier = Modifier.weight(1f)
                    )
                    HorizontalDivider()
                    ArticleDetails(
                        article = selected,
                        sizeLabel = "Compact (1 колонка)",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            WindowWidthSizeClass.Medium -> {
                // Две колонки 1:1
                TwoPane(innerPadding, listWeight = 1f, detailWeight = 1f, selectedId, { selectedId = it }, selected, "Medium (2 колонки)")
            }

            WindowWidthSizeClass.Expanded -> {
                // Две колонки 1:2
                TwoPane(innerPadding, listWeight = 1f, detailWeight = 2f, selectedId, { selectedId = it }, selected, "Expanded (2 колонки)")
            }

            else -> {
                TwoPane(innerPadding, listWeight = 1f, detailWeight = 1f, selectedId, { selectedId = it }, selected, "Other")
            }
        }
    }
}

@Composable
private fun TwoPane(
    innerPadding: PaddingValues,
    listWeight: Float,
    detailWeight: Float,
    selectedId: Int,
    onSelect: (Int) -> Unit,
    selected: Article,
    sizeLabel: String
) {
    Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
        ArticleList(
            selectedId = selectedId,
            onSelect = onSelect,
            modifier = Modifier.weight(listWeight)
        )
        VerticalDivider()
        ArticleDetails(
            article = selected,
            sizeLabel = sizeLabel,
            modifier = Modifier.weight(detailWeight)
        )
    }
}

@Composable
private fun ArticleList(
    selectedId: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(articles, key = { it.id }) { article ->
            val isSelected = article.id == selectedId
            Card(
                onClick = { onSelect(article.id) },
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Text(
                    text = article.title,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

@Composable
private fun ArticleDetails(
    article: Article,
    sizeLabel: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = sizeLabel, style = MaterialTheme.typography.labelMedium)
        Text(text = article.title, style = MaterialTheme.typography.headlineSmall)
        Text(text = article.text, style = MaterialTheme.typography.bodyLarge)
    }
}
