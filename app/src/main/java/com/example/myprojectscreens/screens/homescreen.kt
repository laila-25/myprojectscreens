
package com.example.myprojectscreens.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

data class Project(
    val name: String,
    val description: String,
    val route: String
)

val projects = listOf(
    Project("Lemonade", "Make your own lemonade", "lemonade"),
    Project("Dice Roller", "Roll the dice", "dice"),
    Project("Products", "Explore products", "products"),
    Project("Task Manager", "Manage your tasks", "taskmanager"),
    Project("Compose Quadrant", "Explore Compose layouts", "quadrant"),
    Project("Practice Compose", "Practice Compose basics", "practice")
)

val cardColors = listOf(
    Color(0xFFFFE0E6),
    Color(0xFFE4E0FF),
    Color(0xFFDDF2E5),
    Color(0xFFFFEBCB),
    Color(0xFFDCEEFF),
    Color(0xFFFFE2D2)
)

@Composable
fun HomeScreen(
    onProjectClick: (String) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFAF4))
            .statusBarsPadding()
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "My Projects",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF393047)
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "A little collection of things I've built ",
            fontSize = 14.sp,
            color = Color(0xFF8D8491)
        )

        Spacer(modifier = Modifier.height(28.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            contentPadding = PaddingValues(bottom = 20.dp)
        ) {

            itemsIndexed(projects) { index, project ->

                Card(
                    onClick = {
                        onProjectClick(project.route)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(145.dp),

                    shape = RoundedCornerShape(24.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = cardColors[index]
                    ),

                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 0.dp
                    )
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.Center
                    ) {

                        Text(
                            text = project.name,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF393047)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = project.description,
                            fontSize = 12.sp,
                            color = Color(0xFF716978),
                            lineHeight = 17.sp
                        )
                    }
                }
            }
        }
    }
}
