package com.example.gamer_app

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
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
fun Store(navController: NavController = rememberNavController(),modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {
        // 🛒 Main product list
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp) // add bottom space for FAB
        ) {
            ProductCard(R.drawable.logo_gamer, "Resident Evil", "wooooooow", "22")
            ProductCard(R.drawable.logo_gamer, "Resident Evil", "wooooooow", "22")
            ProductCard(R.drawable.logo_gamer, "Resident Evil", "wooooooow", "22")
            ProductCard(R.drawable.logo_gamer, "Resident Evil", "wooooooow", "22")
            ProductCard(R.drawable.logo_gamer, "Resident Evil", "wooooooow", "22")
        }

        // ➕ Floating Action Button (bottom-right corner)
        FloatingActionButton(
            onClick = { /* handle button click */ },
            containerColor = GamerRed,
            contentColor = Color.White,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.logo_gamer), // change to add icon if needed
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
            // Left: Product image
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

            // Right: Text and icon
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

                // Bookmark or favorite icon
                Icon(
                    painter = painterResource(id = R.drawable.logo_gamer), // change to bookmark icon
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

@Preview(showBackground = true)
@Composable
fun PreviewStore() {
    GamerAppTheme {
        Store()
    }
}
