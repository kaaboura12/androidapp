package com.example.gamer_app

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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

data class Product(
    val image: Int,
    val title: String,
    val subtitle: String,
    val price: String
)


@Composable
fun Profil(navController: NavController = rememberNavController(),modifier: Modifier = Modifier) {
    // Sample bookmarked products
    val bookmarkedProducts = listOf(
        Product(
            image = R.drawable.logo_gamer, // Replace with actual game image
            title = "Red Dead Redemption 2",
            subtitle = "PS4 Games",
            price = "70.0"
        ),
        Product(
            image = R.drawable.logo_gamer, // Replace with actual game image
            title = "Grand Theft Auto 5",
            subtitle = "PS4 Games",
            price = "59.99"
        )
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Profile Header
        item {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Profile Image
                Image(
                    painter = painterResource(id = R.drawable.logo_gamer),
                    contentDescription = "Profile Picture",
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE91E63)),
                    contentScale = ContentScale.Crop
                )

                // Full Name
                Text(
                    text = "FullName",
                    style = TextStyle(
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                )

                // Email
                Text(
                    text = "Email",
                    style = TextStyle(
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                )

                // Edit Profile Button
                Button(
                    onClick = { /* Handle edit profile */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE91E63)
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Text(
                        text = "Edit Profile",
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        // Bookmarks Section
        item {
            Text(
                text = "Bookmarks",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            )
        }

        // Bookmarked Products
        items(bookmarkedProducts) { product ->
            ProductCard(
                image = product.image,
                title = product.title,
                subtitle = product.subtitle,
                price = product.price
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewProfile() {
    GamerAppTheme {
        Profil()
    }
}