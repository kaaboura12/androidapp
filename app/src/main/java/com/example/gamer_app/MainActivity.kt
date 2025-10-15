package com.example.gamer_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gamer_app.ui.theme.GamerAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var showTopBar by remember { mutableStateOf(false) } // static state
            val navController = rememberNavController()

            GamerAppTheme {
                Scaffold(
                    topBar = { if (showTopBar) CustomTopBar(navController) },
                    bottomBar = { CustomNavBar(navController) },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    NavHost(navController = navController, startDestination = "Splashscreen") {
                        composable("Splashscreen") {
                            showTopBar = false
                            SplashScreen1(navController)
                        }
                        composable("Signin") {
                            showTopBar = false
                            Signin(navController)
                        }
                        composable("Signup") {
                            showTopBar = false
                            Signup(navController)
                        }
                        composable("ResetPassword") {
                            showTopBar = false
                            RessetPassword(navController)
                        }
                        composable("ValidatorScreen") {
                            showTopBar = false
                            ValidationScreen(navController)
                        }
                        composable("ForgotPassword") {
                            showTopBar = false
                            ForgetPassword(navController)
                        }
                        composable("News") {
                            showTopBar = true  // show top bar on this page
                            News(navController)
                        }
                        composable("Store") {
                            showTopBar = true  // show top bar on this page
                            Store(navController)
                        }
                        composable("Profile") {
                            showTopBar = true  // show top bar on this page
                            Profil(navController)
                        }
                    }

                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CustomTopBar(navController: NavController) {
    var expanded by remember { mutableStateOf(false) }
    var dialogOpen by remember { mutableStateOf(false) }
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Black,
            titleContentColor = Color.White
        ),
        title = { Text(text = "Nascar") },
        navigationIcon = {
            IconButton(onClick = {

            }) {
                Icon(imageVector = Icons.Filled.Menu, contentDescription = "", tint = Color.White)
            }
        },
        actions = {
            IconButton(onClick = {
                navController.navigate("about")
            }) {
                Icon(
                    imageVector = Icons.Filled.Info, contentDescription = "", tint = Color.White
                )
            }
            IconButton(onClick = { expanded = !expanded }) {
                Icon(imageVector = Icons.Filled.MoreVert, contentDescription = "", tint = Color.White)
                Box(modifier = Modifier.wrapContentSize(Alignment.TopEnd)) {
                    DropdownMenu(expanded, onDismissRequest = { expanded = false }) {
                        DropdownMenuItem(text = { Text(text = "Logout") }, onClick = { dialogOpen = true })
                    }
                    if (dialogOpen) {
                        AlertDialog(
                            title = { Text("Logout") },
                            text = { Text("Are you sure you want to logout?") },
                            confirmButton = { Button(onClick = {}) { Text("Yes") } },
                            dismissButton = { Button(onClick = { dialogOpen = false }) { Text("Cancel") } },
                            onDismissRequest = { dialogOpen = false }
                        )

                    }

                }

            }

        }
    )
}

@Composable
private fun CustomNavBar(navController: NavController) {
    var selectedItem by remember { mutableIntStateOf(0) }
    NavigationBar {
        myNavItems.forEachIndexed { index, item ->
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = if (selectedItem == index) item.selectedIcon else item.icon,
                        contentDescription = ""
                    )
                },
                label = { Text(item.label) },
                selected = selectedItem == index,
                onClick = { selectedItem = index
                    navController.navigate(item.route)
                }
            )
        }


    }
}



