package com.example.gamer_app

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.gamer_app.ui.theme.GamerAppTheme

// Renamed class to avoid redeclaration
data class ProfileProduct(
    val image: Int,
    val title: String,
    val subtitle: String,
    val price: String
)

@Composable
fun Profil(
    navController: NavController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    val bookmarkedProducts = listOf(
        ProfileProduct(
            image = R.drawable.logo_gamer,
            title = "Red Dead Redemption 2",
            subtitle = "PS4 Games",
            price = "70.0"
        ),
        ProfileProduct(
            image = R.drawable.logo_gamer,
            title = "Grand Theft Auto 5",
            subtitle = "PS4 Games",
            price = "59.99"
        )
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        /** --- Profile Header --- **/
        item {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo_gamer),
                    contentDescription = "Profile Picture",
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE91E63)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Full Name",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "email@example.com",
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { /* TODO: Edit profile */ },
                    modifier = Modifier
                        .fillMaxWidth(0.6f)
                        .height(48.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE91E63)
                    )
                ) {
                    Text("Edit Profile", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }

        /** --- Bookmarks Title --- **/
        item {
            Text(
                text = "Bookmarks",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        /** --- Bookmarked Products List --- **/
        items(bookmarkedProducts) { product ->
            ProductCard(
                image = product.image,
                title = product.title,
                subtitle = product.subtitle,
                price = product.price
            )
        }

        /** --- Add Bottom Padding so the last item isn't hidden --- **/
        item {
            Spacer(modifier = Modifier.height(24.dp))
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
