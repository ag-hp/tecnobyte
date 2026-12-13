package org.ies.tecnobyte

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.ies.tecnobyte.ui.theme.TecnoByteTheme

class Login : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TecnoByteTheme {
                LoginContent()
            }
        }
    }
}

@Composable
fun LoginContent() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Logotipo
            Image(
                painter = painterResource(id = R.drawable.tblogo),
                contentDescription = "Logo TecnoByte",
                modifier = Modifier.size(120.dp)
            )
            Text(text = "TecnoByte", fontSize = 30.sp, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(30.dp))

            // Texto iniciar sesión
            Text(text = "Iniciar sesión")

            Spacer(modifier = Modifier.height(10.dp))

            // Campo correo
            TextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Contraseña con puntos
            TextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña") },
                visualTransformation = if (passwordVisible) VisualTransformation.None
                else PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            // Mostrar contraseña
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = passwordVisible,
                    onCheckedChange = { passwordVisible = it }
                )
                Text(text = "Mostrar contraseña")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Botones cancelar y entrar:
            Row(modifier = Modifier.fillMaxWidth()) {

                // Boton1 - cancelar
                Button(
                    onClick = {
                        // borra lo escrito
                        email = ""
                        password = ""
                        message = ""
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = "CANCELAR")
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Boton2 - entrar
                Button(
                    onClick = {
                        message = "Email o contraseña incorrectos"

                        if (email == "admin@tecnobyte.com") {
                            if (password == "admin123") {
                                message = "Bienvenido/a a TecnoByte!!"
                            }
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = "ENTRAR")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(text = message)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    TecnoByteTheme {
        LoginContent()
    }
}