package com.example.gamer_app

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
fun News(navController: NavController = rememberNavController(),modifier: Modifier = Modifier){
    Column(modifier = modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background)
        .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        NewsItem("amin","hghdghdghd",R.drawable.top_new_of_the_day_thumbnail_1170123120130)
        NewsItem("amin","hghdghdghd",R.drawable._x1_hub_thelegendofzelda_totk)
        NewsItem("amin","hghdghdghd",R.drawable.logo_gamer)

    }

}

@Composable
fun NewsItem(title: String, description: String, image: Int) {
    Card(
        onClick = {},
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 10.dp),
        modifier = Modifier
            .padding(vertical = 10.dp)
            .fillMaxWidth(0.9f)
            .height(350.dp)
    ) {

        Image(
            painter = painterResource(id = image),
            contentDescription = "",
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .fillMaxWidth(1f)
                .height(175.dp)
        )
        Text(
            text = title, modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(), style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 18.sp)
        )
        Text(
            text = description,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth()

        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                text = "Register Now",
                color = GamerRed,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.clickable {
                    // Handle click
                }
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun Preview() {
    GamerAppTheme {
        News()
    }
}