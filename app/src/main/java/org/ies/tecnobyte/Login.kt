package org.ies.tecnobyte

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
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
        enableEdgeToEdge()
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
    var verPassword by remember { mutableStateOf(false) }
    var mensaje by remember { mutableStateOf("") }

    // para poder abrir la pantalla de registro
    val context = LocalContext.current

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. Logo y nombre de la app
            Image(
                painter = painterResource(id = R.drawable.tb-logo),
                contentDescription = "Logo TecnoByte",
                modifier = Modifier
                    .size(120.dp)
                    .background(Color(0xFF1A1F29), RoundedCornerShape(24.dp))
            )
            Text(
                text = "TecnoByte",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A1F29)
            )
            Text(text = "Iniciar sesión")

            Spacer(modifier = Modifier.height(30.dp))

            // 2. Email
            Text(text = "Email:", modifier = Modifier.fillMaxWidth())
            TextField(
                value = email,
                onValueChange = {
                    val it = null
                    email = it
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 3. Contraseña
            Text(text = "Contraseña:", modifier = Modifier.fillMaxWidth())
            TextField(
                value = password,
                onValueChange = {
                    val it = null
                    password = it
                },
                visualTransformation = if (verPassword) VisualTransformation.None else PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            // 4. Checkbox para ver la contraseña
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Checkbox(
                    checked = verPassword,
                    onCheckedChange = { verPassword = it }
                )
                Text(text = "Mostrar contraseña")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 5. Botón entrar
            Button(
                onClick = {
                    if (email == "" || password == "") {
                        mensaje = "Rellena todos los campos"
                    } else if (email == "admin@tecnobyte.com" && password == "admin123") {
                        mensaje = "¡Bienvenido/a a TecnoByte!"
                    } else {
                        mensaje = "Email o contraseña incorrectos"
                    }
                },
                shape = RoundedCornerShape(4.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A1F29)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "ENTRAR")
            }

            // 6. Mensaje
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = mensaje)

            // 7. Ir al registro
            TextButton(
                onClick = {
                    context.startActivity(Intent(context, Register::class.java))
                }
            ) {
                Text(text = "¿No tienes cuenta? Regístrate")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    TecnoByteTheme {
        LoginContent()
    }
}