package com.example.halamanloginapp
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.halamanloginapp.ui.theme.HalamanLoginAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HalamanLoginAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Semua logika dan tampilan ada di sini
                    AppContent()
                }
            }
        }
    }
}

@Composable
fun AppContent() {
    var currentPage by remember { mutableStateOf("login") } // "login" atau "detail"
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    if (currentPage == "login") {
        LoginScreen(
            email = email,
            password = password,
            onEmailChange = { email = it },
            onPasswordChange = { password = it },
            onLoginClick = {
                // Saat login berhasil → pindah ke detail
                currentPage = "detail"
            },
            onDaftarClick = {
                // Tombol daftar juga menuju halaman detail
                currentPage = "detail"
            }
        )
    } else {
        DetailScreen(
            nim = "235150600111001",
            nama = "Muhammad Habib",
            email = email,
            onDaftarClick = {
                // Kembali ke halaman login
                currentPage = "login"
            }
        )
    }
}

@Composable
fun LoginScreen(
    email: String,
    password: String,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    onDaftarClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Halaman Login", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = onPasswordChange,
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onLoginClick,
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("LOGIN")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onDaftarClick,
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("DAFTAR")
        }
    }
}

@Composable
fun DetailScreen(
    nim: String,
    nama: String,
    email: String,
    onDaftarClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Halaman Detail", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "NIM: $nim", style = MaterialTheme.typography.titleMedium)
        Text(text = "Nama: $nama", style = MaterialTheme.typography.titleMedium)
        Text(text = "Email: $email", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onDaftarClick,
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("DAFTAR")
        }
    }
}
