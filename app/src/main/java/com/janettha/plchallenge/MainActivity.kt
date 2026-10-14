package com.janettha.plchallenge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.janettha.plchallenge.core.presentation.designsystem.theme.PLChallengeTheme
import com.janettha.plchallenge.screens.OrderSummaryScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            enableEdgeToEdge()
            PLChallengeTheme {
                Scaffold(modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
                ) { innerPadding ->
                    Column (modifier = Modifier
                        .padding(innerPadding)
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(18.dp)
                        ) {
                            Image(
                                modifier = Modifier,
                                painter = painterResource(R.drawable.arrow_back),
                                contentDescription = ""
                            )
                            Text(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1f),
                                text = "Order Summary",
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurface,
                                style = MaterialTheme.typography.titleLarge
                            )
                        }
                        OrderSummaryScreen()
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ThousandsSeparatorPickerPreview() {
    PLChallengeTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Text(modifier = Modifier.padding(innerPadding),
                text = "hola")
        }
    }
}
