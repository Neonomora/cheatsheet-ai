package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF5F5F5)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(WindowInsets.systemBars.asPaddingValues())
                .padding(horizontal = 16.dp)
        ) {

            item {
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Spacer(modifier = Modifier.height(16.dp))

                    // Logo
                    Icon(
                        painter = painterResource(id = R.drawable.ic_logo),
                        contentDescription = null,
                        tint = Color(0xFFFF9800),
                        modifier = Modifier
                            .size(100.dp)
                            .align(Alignment.CenterHorizontally)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    SearchAndFilter()

                    Spacer(modifier = Modifier.height(24.dp))

                    SectionTitle("recommendations for typical Indonesian food")

                    FoodGrid()

                    Spacer(modifier = Modifier.height(16.dp))

                    SectionTitle("best selling food this year")

                    BestSellingList()

                    Spacer(modifier = Modifier.height(16.dp))

                    SectionTitle("About Us")

                    AboutSection()

                    Spacer(modifier = Modifier.height(40.dp))
                }
            }
        }
    }
}

@Composable
fun SearchAndFilter() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // 🔍 Search Bar
        OutlinedTextField(
            value = "",
            onValueChange = {},
            placeholder = { Text("Find Food & Drinks") },
            singleLine = true,
            modifier = Modifier
                .weight(1f)
                .height(50.dp),
            shape = RoundedCornerShape(16.dp),
            leadingIcon = {
                Icon(
                    painterResource(id = R.drawable.ic_search),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.Transparent,
                focusedBorderColor = Color.Transparent,
                unfocusedContainerColor = Color(0xFFF0F0F0),
                focusedContainerColor = Color(0xFFF0F0F0)
            )
        )

        Spacer(modifier = Modifier.width(8.dp))

        // ⚙️ Filter Button
        Box(
            modifier = Modifier
                .size(50.dp)
                .background(
                    color = Color(0xFFF0F0F0),
                    shape = RoundedCornerShape(16.dp)
                )
                .clickable { },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_filter),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun FoodGrid() {
    Column {

        Row {
            FoodItem("Rendang", R.drawable.rendang, Modifier.weight(1f))
            Spacer(modifier = Modifier.width(8.dp))
            FoodItem("Pempek", R.drawable.pempek, Modifier.weight(1f))
            Spacer(modifier = Modifier.width(8.dp))
            FoodItem("Rawon", R.drawable.rawon, Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            FoodItem("Soto Ayam", R.drawable.soto, Modifier.weight(1f))
            Spacer(modifier = Modifier.width(8.dp))
            FoodItem("Sate Ayam", R.drawable.sate, Modifier.weight(1f))
            Spacer(modifier = Modifier.width(8.dp))
            FoodItem("Gudeg", R.drawable.gudeg, Modifier.weight(1f))
        }
    }
}

@Composable
fun FoodItem(title: String, image: Int, modifier: Modifier) {
    Column(modifier = modifier) {
        Image(
            painter = painterResource(id = image),
            contentDescription = title,
            modifier = Modifier
                .height(80.dp)
                .fillMaxWidth(),
            contentScale = ContentScale.Crop
        )
        Text(title, fontSize = 12.sp)
    }
}

@Composable
fun BestSellingList() {
    Column {

        BestItem(
            "Rendang",
            "Beyond a dish, it's a heritage...",
            R.drawable.rendang
        )

        BestItem(
            "Nasi Goreng",
            "The simple joy of savory rice...",
            R.drawable.nasigoreng
        )

        BestItem(
            "Sate Kambing",
            "The legendary Indonesian charcoal-grilled skewer",
            R.drawable.sate
        )
    }
}

@Composable
fun BestItem(title: String, desc: String, image: Int) {
    Row(modifier = Modifier.padding(vertical = 8.dp)) {

        Image(
            painter = painterResource(id = image),
            contentDescription = null,
            modifier = Modifier.size(60.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(8.dp))

        Column {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(desc, fontSize = 12.sp)
        }
    }
}

@Composable
fun AboutSection() {
    Text(
        text = "we believe that authentic food is a bridge to the rich culture and warm hospitality of Indonesia...",
        fontSize = 12.sp
    )
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}
