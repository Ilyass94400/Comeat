package com.ilyass.comeatapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    LoginScreen()
                }
            }
        }
    }
}

@Composable
fun LoginScreen() {
    val context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var mdp by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Connexion Comeat", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))
        TextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
        TextField(value = mdp, onValueChange = { mdp = it }, label = { Text("Mot de passe") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                RetrofitClient.instance.login(email, mdp).enqueue(object : Callback<Utilisateur> {
                    override fun onResponse(call: Call<Utilisateur>, response: Response<Utilisateur>) {
                        if (response.isSuccessful && response.body() != null) {
                            val intent = Intent(context, AccueilActivity::class.java)
                            context.startActivity(intent)
                        } else {
                            Toast.makeText(context, "Erreur identifiants", Toast.LENGTH_SHORT).show()
                        }
                    }
                    override fun onFailure(call: Call<Utilisateur>, t: Throwable) {
                        Toast.makeText(context, "Erreur réseau", Toast.LENGTH_SHORT).show()
                    }
                })
            }
        ) {
            Text("Se connecter")
        }
    }
}