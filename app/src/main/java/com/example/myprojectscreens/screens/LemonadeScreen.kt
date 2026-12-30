
package com.example.myprojectscreens.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

import com.example.myprojectscreens.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LemonadeScreen(onBack: () -> Unit) {

    var currentStep by remember { mutableIntStateOf(1) }
    var squeezeCount by remember { mutableIntStateOf(0)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("← Back")
                    }
                },
                title = {
                    Text(
                        text = "Lemonade",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { innerPadding ->

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            when (currentStep) {

                1 -> LemonTextAndImage(
                    text = "Tap the lemon tree to select a lemon",
                    image = R.drawable.lemon_tree,
                    description = "Lemon tree",
                    onClick = {
                        currentStep = 2
                        squeezeCount = (2..4).random()
                    }
                )

                2 -> LemonTextAndImage(
                    text = "Keep tapping the lemon to squeeze it",
                    image = R.drawable.lemon_squeeze,
                    description = "Lemon being squeezed",
                    onClick = {
                        squeezeCount--

                        if (squeezeCount == 0) {
                            currentStep = 3
                        }
                    }
                )

                3 -> LemonTextAndImage(
                    text = "Tap the lemonade glass to drink",
                    image = R.drawable.lemon_drink,
                    description = "Glass of lemonade",
                    onClick = {
                        currentStep = 4
                    }
                )

                4 -> LemonTextAndImage(
                    text = "The glass is empty. Tap to start again",
                    image = R.drawable.lemon_restart,
                    description = "Empty glass",
                    onClick = {
                        currentStep = 1
                    }
                )
            }
        }
    }
}

@Composable
fun LemonTextAndImage(
    text: String,
    image: Int,
    description: String,
    onClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Button(
            onClick = onClick,
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer
            )
        ) {

            Image(
                painter = painterResource(image),
                contentDescription = description,
                modifier = Modifier
                    .width(180.dp)
                    .height(180.dp)
                    .padding(8.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = text,
            fontSize = 16.sp,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
