package com.janettha.plchallenge.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.janettha.plchallenge.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.janettha.plchallenge.core.presentation.designsystem.theme.GreenHigh
import com.janettha.plchallenge.core.presentation.designsystem.theme.OrangePrimary
import com.janettha.plchallenge.core.presentation.designsystem.theme.PLChallengeTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun OrderSummaryScreen(
    modifier: Modifier = Modifier
) {

    val scope = rememberCoroutineScope()

    var state by remember { mutableStateOf(OrderState.READY) }
    var clicks by remember { mutableIntStateOf(0) }
    var requestStarted by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            CardItem()
            HorizontalDivider(
                modifier = Modifier
                    .padding(vertical = 16.dp)
            )
            Text(
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .fillMaxWidth(),
                text = "Debug info",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            ItemInfo(title = "Clicks", count = clicks.toString())
            ItemInfo(title = "Requested started", count = requestStarted.toString())

            StatusLabel(state)
        }
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                modifier = Modifier.fillMaxWidth(),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = OrangePrimary
                ),
                onClick = {
                    when(state) {
                        OrderState.PROCESSING -> {
                            clicks++
                        }
                        else -> {
                            clicks++
                            requestStarted++
                            state = OrderState.PROCESSING
                            scope.launch {
                                delay(3000L)
                                state = OrderState.DONE
                            }
                        }
                    }
                },
            ) {
                Text(
                    modifier = Modifier
                        .background(OrangePrimary)
                    , text = "Place Order")
            }
        }
    }
}

@Preview
@Composable
private fun CardItem() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White,
            contentColor = Color.White
        )
    ) {
        Row (
            modifier = Modifier,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                modifier = Modifier
                    .padding(vertical = 12.dp, horizontal = 16.dp),
            ) {
                Image(
                    modifier = Modifier
                        .height(80.dp)
                        .width(80.dp)
                        .clip(shape = RoundedCornerShape(16.dp)),
                    painter = painterResource(R.drawable.cafe),
                    contentScale = ContentScale.Crop,
                    contentDescription = "",
                )
            }
            Column(
                modifier = Modifier
                    .padding(top = 16.dp, bottom = 16.dp, end = 8.dp)
                    .background(Color.White)
            ) {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.headlineMedium,
                    text = "Premium Coffee Pack",
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.labelSmall,
                    text = "Arabica blend • 250g",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    style = MaterialTheme.typography.titleLarge,
                    text = "$24.99",
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
private fun ItemInfo(
    title: String = "",
    count: String = ""
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White,
            contentColor = Color.White
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .background(Color.White),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                modifier = Modifier
                    .wrapContentWidth(),
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                modifier = Modifier
                    .weight(1f),
                style = MaterialTheme.typography.headlineMedium,//Typography.headlineMedium,
                textAlign = TextAlign.End,
                color = MaterialTheme.colorScheme.onSurface,
                text = count
            )
        }
    }
}

@Composable
private fun StatusLabel(orderState: OrderState) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .padding(vertical = 8.dp)
    ) {
        Canvas(modifier = Modifier.size(8.dp)) {
            drawCircle(color = when(orderState) {
                OrderState.PROCESSING -> Color(OrangePrimary.toArgb())
                OrderState.DONE -> Color(GreenHigh.toArgb())
                else -> Color.White
            })
        }

        Text(
            modifier = Modifier
                .padding(start = 8.dp)
                .fillMaxWidth(),
            text = when(orderState) {
                OrderState.PROCESSING -> "Processing..."
                OrderState.DONE -> "Done"
                else -> ""
            },
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }

}

@Preview()
@Composable
private fun OrderSummaryScreenPreview() {
    PLChallengeTheme {
        OrderSummaryScreen()
    }
}