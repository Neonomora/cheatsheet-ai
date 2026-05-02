package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Food(
    val name: String,
    val price: String,
    val image: Int
)

@Composable
fun MenuGridScreen(onBackClick: () -> Unit = {}) {

    val foods = listOf(
        Food("Rendang", "Rp.38,000", R.drawable.rendang),
        Food("Soto Ayam", "Rp.25,000", R.drawable.soto),
        Food("Pempek", "Rp.20,000", R.drawable.pempek),
        Food("Sate Ayam", "Rp.68,000", R.drawable.sate),
        Food("Nasi Goreng", "Rp.20,000", R.drawable.nasigoreng),
        Food("Sate Kambing", "Rp.120,000", R.drawable.sate),
        Food("Gudeg", "Rp.7,000", R.drawable.gudeg),
        Food("Rawon", "Rp.25,000", R.drawable.rawon)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(WindowInsets.systemBars.asPaddingValues())
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(16.dp))

        // Logo
        Icon(
            painter = painterResource(id = R.drawable.ic_logo),
            contentDescription = null,
            tint = androidx.compose.ui.graphics.Color(0xFFFF9800),
            modifier = Modifier.size(100.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(foods) { food ->
                FoodCard(food)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "< Go back",
            fontSize = 12.sp,
            modifier = Modifier
                .clickable { onBackClick() }
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun FoodCard(food: Food) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = food.image),
            contentDescription = food.name,
            modifier = Modifier
                .height(90.dp)
                .fillMaxWidth(),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = food.name,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )

        Text(
            text = food.price,
            fontSize = 11.sp
        )
    }
}
