
package com.example.myprojectscreens.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun ComposeQuadrantScreen(onBack: () -> Unit) {

    Column(
        modifier = Modifier.fillMaxSize()
            .statusBarsPadding()
    ) {

        TextButton(
            onClick = onBack,
            modifier = Modifier.padding(start = 8.dp)
        ) {
            Text("← Back to Home")
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
        ) {

            Row(
                modifier = Modifier.weight(1f)
            ) {
                Quadrant(
                    title = "Text composable",
                    description = "Displays text and follows Material Design guidelines.",
                    backgroundColor = Color(0xFFEADDFF),
                    modifier = Modifier.weight(1f)
                )

                Quadrant(
                    title = "Image composable",
                    description = "Creates a composable that displays an image.",
                    backgroundColor = Color(0xFFD0BCFF),
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier.weight(1f)
            ) {
                Quadrant(
                    title = "Row composable",
                    description = "Places its children in a horizontal sequence.",
                    backgroundColor = Color(0xFFB69DF8),
                    modifier = Modifier.weight(1f)
                )

                Quadrant(
                    title = "Column composable",
                    description = "Places its children in a vertical sequence.",
                    backgroundColor = Color(0xFFF6EDFF),
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun Quadrant(
    title: String,
    description: String,
    backgroundColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = description,
            textAlign = TextAlign.Justify
        )
    }
}
