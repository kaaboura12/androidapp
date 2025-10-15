package com.example.gamer_app

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.gamer_app.ui.theme.GamerAppTheme
import kotlinx.coroutines.delay

@Composable
fun SplashScreen1(navController: NavController, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo_gamer),
            contentDescription = "GAMER Logo",
            modifier = Modifier.size(200.dp)
        )
    }

    LaunchedEffect(Unit) {
        delay(2000)
        navController.navigate("Signin") {
            popUpTo("Splashscreen") { inclusive = true }
        }
    }
}

@Preview(showBackground = true, name = "Splash Screen Light Mode")
@Composable
fun SplashScreenLightPreview() {
    GamerAppTheme(darkTheme = false) {
        SplashScreen1(navController = rememberNavController())
    }
}

@Preview(showBackground = true, name = "Splash Screen Dark Mode")
@Composable
fun SplashScreenDarkPreview() {
    GamerAppTheme(darkTheme = true) {
        SplashScreen1(navController = rememberNavController())
    }
}
