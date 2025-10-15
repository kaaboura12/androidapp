package com.example.gamer_app

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
// Removed material icons dependency - using text-based icons instead
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.gamer_app.ui.theme.*

@Composable
fun ValidationScreen(navController: NavController = rememberNavController(), modifier: Modifier = Modifier) {
    var otpCode by remember { mutableStateOf(List(4) { "" }) }
    val canProceed = otpCode.all { it.isNotBlank() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Back button row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Text(
                    text = "←",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Title
        Text(
            text = "Enter the code sent to you by Email or Mobile number",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(48.dp))

        // OTP Input Fields
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
        ) {
            repeat(4) { index ->
                OTPInputField(
                    value = otpCode[index],
                    onValueChange = { newValue ->
                        if (newValue.length <= 1 && newValue.all { it.isDigit() }) {
                            otpCode = otpCode.toMutableList().apply { 
                                this[index] = newValue 
                            }
                        }
                    },
                    modifier = Modifier.size(60.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        // VERIFY Button
        Button(
            onClick = { navController.navigate("ResetPassword") },
            enabled = canProceed,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = GamerRed,
                contentColor = GamerWhite,
                disabledContainerColor = GamerRed.copy(alpha = 0.6f),
                disabledContentColor = GamerWhite.copy(alpha = 0.7f)
            ),
            shape = RoundedCornerShape(25.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
        ) {
            Text(
                "VERIFY",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            "Didn't receive a verification code?",
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Resend Code",
            color = GamerRed,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.clickable {
                // Handle resend code
                println("Resend code clicked!")
            }
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Number Pad
        NumberPad(
            onNumberClick = { number ->
                val firstEmptyIndex = otpCode.indexOfFirst { it.isEmpty() }
                if (firstEmptyIndex != -1) {
                    otpCode = otpCode.toMutableList().apply { 
                        this[firstEmptyIndex] = number.toString() 
                    }
                }
            },
            onBackspaceClick = {
                val lastFilledIndex = otpCode.indexOfLast { it.isNotEmpty() }
                if (lastFilledIndex != -1) {
                    otpCode = otpCode.toMutableList().apply { 
                        this[lastFilledIndex] = "" 
                    }
                }
            }
        )

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
fun OTPInputField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        textStyle = TextStyle(
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface
        ),
        singleLine = true,
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .border(
                width = 2.dp,
                color = if (value.isNotEmpty()) GamerRed else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                shape = RoundedCornerShape(8.dp)
            )
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(16.dp)
    )
}

@Composable
fun NumberPad(
    onNumberClick: (Int) -> Unit,
    onBackspaceClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // First row: 1, 2, 3
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
        ) {
            repeat(3) { index ->
                NumberButton(
                    number = index + 1,
                    onClick = { onNumberClick(index + 1) }
                )
            }
        }
        
        // Second row: 4, 5, 6
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
        ) {
            repeat(3) { index ->
                NumberButton(
                    number = index + 4,
                    onClick = { onNumberClick(index + 4) }
                )
            }
        }
        
        // Third row: 7, 8, 9
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
        ) {
            repeat(3) { index ->
                NumberButton(
                    number = index + 7,
                    onClick = { onNumberClick(index + 7) }
                )
            }
        }
        
        // Fourth row: empty, 0, backspace
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
        ) {
            // Empty space
            Spacer(modifier = Modifier.size(64.dp))
            
            // 0 button
            NumberButton(
                number = 0,
                onClick = { onNumberClick(0) }
            )
            
            // Backspace button
            Button(
                onClick = onBackspaceClick,
                modifier = Modifier.size(64.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface
                ),
                shape = RoundedCornerShape(32.dp)
            ) {
                Text(
                    "⌫",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun NumberButton(
    number: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier.size(64.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        shape = RoundedCornerShape(32.dp)
    ) {
        Text(
            text = number.toString(),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true, name = "Validation Screen Light Mode")
@Composable
fun ValidationScreenLightPreview() {
    GamerAppTheme(darkTheme = false) {
        ValidationScreen()
    }
}

@Preview(showBackground = true, name = "Validation Screen Dark Mode")
@Composable
fun ValidationScreenDarkPreview() {
    GamerAppTheme(darkTheme = true) {
        ValidationScreen()
    }
}