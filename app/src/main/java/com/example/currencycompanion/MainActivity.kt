package com.example.currencycompanion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.currencycompanion.ui.theme.CurrencyCompanionTheme
import androidx.lifecycle.ViewModelProvider
import com.example.currencycompanion.viewmodel.CurrencyViewModel
import com.example.currencycompanion.viewmodel.PlacesViewModel
import android.util.Log



class MainActivity : ComponentActivity() {

    private lateinit var currencyViewModel: CurrencyViewModel
    private lateinit var placesViewModel: PlacesViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // Create the ViewModel
        currencyViewModel =
            ViewModelProvider(this)[CurrencyViewModel::class.java]
        placesViewModel =
            ViewModelProvider(this)[PlacesViewModel::class.java]

        Log.d("GeoapifyTest", "PlacesViewModel initialized")
        setContent {
            CurrencyCompanionTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

