package com.example.listtheme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Modifier
import com.example.listtheme.ui.theme.ListThemeTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ListThemeTheme {
                Scaffold(
                    topBar = { TopAppBar(title = { Text("Список карточек") }) }
                ) { innerPadding ->
                    CardList(
                        items = sampleCards,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
