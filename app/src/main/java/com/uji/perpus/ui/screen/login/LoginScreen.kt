package com.uji.perpus.ui.screen.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.uji.perpus.R


@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit, // Untuk navigasi setelah login berhasil
    loginViewModel: LoginViewModel = viewModel()
) {
    // Mengamati state dari ViewModel
    val uiState by loginViewModel.uiState.collectAsState()

    // Jika login berhasil (misalnya, setelah state diperbarui di ViewModel)
    // Kita panggil navigasi. Untuk sementara, kita cek dari error state.
    // Cara yang lebih baik adalah menggunakan "event" atau "effect".
    LaunchedEffect(uiState.error, uiState.isLoading) {
        if (uiState.error == null && !uiState.isLoading && (uiState.username == "admin" && uiState.password == "1234")) {
            // Cek ini hanyalah contoh. Di aplikasi nyata, ViewModel akan mengirim event.
            if(uiState.username.isNotEmpty()){ // Mencegah trigger di awal
                onLoginSuccess()
            }
        }
    }


    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo
            Image(
                painter = painterResource(id = R.drawable.logo_persigma), // Ganti dengan logo Anda
                contentDescription = "Logo",
                modifier = Modifier.size(80.dp)
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Input Username
            OutlinedTextField(
                value = uiState.username,
                onValueChange = { loginViewModel.onUsernameChange(it) },
                label = { Text("Username") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Input Password
            OutlinedTextField(
                value = uiState.password,
                onValueChange = { loginViewModel.onPasswordChange(it) },
                label = { Text("Password") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                visualTransformation = PasswordVisualTransformation()
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Tombol Login
            Button(
                onClick = { loginViewModel.onLoginClick() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                enabled = !uiState.isLoading // Tombol tidak bisa diklik saat loading
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(
                        color = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                } else {
                    Text("LOGIN")
                }
            }

            // Menampilkan pesan error jika ada
            if (uiState.error != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = uiState.error!!,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}