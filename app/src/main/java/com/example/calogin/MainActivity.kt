package com.example.calogin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LoginScreen()
        }
    }
}

@Composable
fun LoginScreen() {

    val context = LocalContext.current

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(false) }
    var enableNotifications by remember { mutableStateOf(false) }

    val loginText = stringResource(R.string.login)
    val usernameText = stringResource(R.string.username)
    val passwordText = stringResource(R.string.password)
    val rememberMeText = stringResource(R.string.remember_me)
    val enableNotificationsText = stringResource(R.string.enable_notifications)

    val loginSuccessText = stringResource(R.string.login_success)
    val usernameErrorText = stringResource(R.string.username_error)
    val passwordErrorText = stringResource(R.string.password_error)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = loginText,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text(usernameText) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(passwordText) },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(rememberMeText)
            Switch(
                checked = rememberMe,
                onCheckedChange = { rememberMe = it }
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(enableNotificationsText)
            Switch(
                checked = enableNotifications,
                onCheckedChange = { enableNotifications = it }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                when {
                    username.length < 4 -> {
                        Toast.makeText(context, usernameErrorText, Toast.LENGTH_SHORT).show()
                    }
                    password.length < 6 -> {
                        Toast.makeText(context, passwordErrorText, Toast.LENGTH_SHORT).show()
                    }
                    else -> {
                        Toast.makeText(context, loginSuccessText, Toast.LENGTH_SHORT).show()
                        val intent = Intent(context, SecondActivity::class.java)
                        context.startActivity(intent)
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(loginText)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    LoginScreen()
}
