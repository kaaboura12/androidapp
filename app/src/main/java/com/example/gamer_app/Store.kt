package com.example.gamer_app

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.gamer_app.ui.theme.GamerAppTheme
import com.example.gamer_app.ui.theme.GamerRed

@Composable
fun Store(
    navController: NavController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    // 🛒 Dummy product list (you can later replace this with API or ViewModel data)
    val products = listOf(
        Product("Resident Evil", "wooooooow", "22", R.drawable.logo_gamer),
        Product("Call of Duty", "action packed shooter", "45", R.drawable.logo_gamer),
        Product("Zelda: TOTK", "amazing adventure", "59", R.drawable.logo_gamer),
        Product("Cyberpunk 2077", "futuristic open world", "35", R.drawable.logo_gamer),
        Product("Assassin’s Creed", "stealth action classic", "40", R.drawable.logo_gamer),
        Product("Assassin’s Creed", "stealth action classic", "40", R.drawable.logo_gamer),

        )

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {
        // 🧾 Scrollable product list
        LazyColumn(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp) // leave space for FAB
        ) {
            items(products) { product ->
                ProductCard(
                    image = product.imageRes,
                    title = product.title,
                    subtitle = product.subtitle,
                    price = product.price
                )
            }
        }

        // ➕ Floating Action Button
        FloatingActionButton(
            onClick = { /* handle button click */ },
            containerColor = GamerRed,
            contentColor = Color.White,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.logo_gamer), // replace with add icon if available
                contentDescription = "Add Product",
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun ProductCard(
    image: Int,
    title: String,
    subtitle: String,
    price: String
) {
    Card(
        onClick = { /* handle click */ },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 8.dp),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .padding(horizontal = 12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp)
        ) {
            // Product image
            Image(
                painter = painterResource(id = image),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(8.dp))
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Product details
            Row(
                modifier = Modifier
                    .weight(2f)
                    .fillMaxHeight(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                ) {
                    Text(
                        text = title,
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = GamerRed
                        ),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(9.dp))

                    Text(
                        text = subtitle,
                        style = TextStyle(
                            fontSize = 13.sp,
                            color = Color.Gray
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.weight(1f))

                    Text(
                        text = "$price $",
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color.Black
                        )
                    )
                }

                // Favorite/bookmark icon
                Icon(
                    painter = painterResource(id = R.drawable.logo_gamer), // replace with a favorite icon
                    contentDescription = "Bookmark",
                    tint = Color(0xFFE91E63),
                    modifier = Modifier
                        .size(24.dp)
                        .clickable {
                            // Handle bookmark click
                        }
                )
            }
        }
    }
}

// ✅ Data class for cleaner product handling
data class Product(
    val title: String,
    val subtitle: String,
    val price: String,
    val imageRes: Int
)

@Preview(showBackground = true)
@Composable
fun PreviewStore() {
    GamerAppTheme {
        Store()
    }
}
