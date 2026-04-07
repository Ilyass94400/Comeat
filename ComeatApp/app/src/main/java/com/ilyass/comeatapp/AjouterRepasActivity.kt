package com.ilyass.comeatapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

// ... (imports)

class AjouterRepasActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {

                    var date by remember { mutableStateOf("") }
                    var heure by remember { mutableStateOf("") }
                    var couverts by remember { mutableStateOf("") }

                    var specialiteChoisie by remember { mutableStateOf("Marocain") }
                    val options = listOf("Marocain", "Italien", "Français", "Asiatique", "Végétarien")
                    var expanded by remember { mutableStateOf(false) }

                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Proposer un repas", style = MaterialTheme.typography.headlineMedium)
                        Spacer(modifier = Modifier.height(20.dp))

                        TextField(value = date, onValueChange = { date = it }, label = { Text("Date") }, modifier = Modifier.fillMaxWidth())
                        TextField(value = heure, onValueChange = { heure = it }, label = { Text("Heure") }, modifier = Modifier.fillMaxWidth())
                        TextField(value = couverts, onValueChange = { couverts = it }, label = { Text("Places") }, modifier = Modifier.fillMaxWidth())

                        Box(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                            OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
                                Text("Spécialité : $specialiteChoisie")
                            }
                            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                                options.forEach { selection ->
                                    DropdownMenuItem(
                                        text = { Text(selection) },
                                        onClick = {
                                            specialiteChoisie = selection
                                            expanded = false
                                        }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Button(
                            modifier = Modifier.fillMaxWidth(),
                            onClick = {
                                val idSpec = when (specialiteChoisie) {
                                    "Marocain" -> 1
                                    "Italien" -> 2
                                    "Français" -> 3
                                    "Asiatique" -> 4
                                    "Végétarien" -> 5
                                    else -> 1
                                }

                                val nbPlaces = couverts.toIntOrNull() ?: 0

                                RetrofitClient.instance.ajouterRepas(date, heure, nbPlaces, idSpec)
                                    .enqueue(object : Callback<ResponseBody> {
                                        override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>) {
                                            if (response.isSuccessful) {
                                                Toast.makeText(this@AjouterRepasActivity, "Repas ajouté avec succès !", Toast.LENGTH_SHORT).show()
                                                finish() // On ferme l'écran et on revient à l'accueil
                                            } else {
                                                Toast.makeText(this@AjouterRepasActivity, "Erreur serveur : ${response.code()}", Toast.LENGTH_SHORT).show()
                                            }
                                        }

                                        override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
                                            Toast.makeText(this@AjouterRepasActivity, "Erreur réseau : ${t.message}", Toast.LENGTH_LONG).show()
                                        }
                                    })
                            }
                        ) {
                            Text("Enregistrer")
                        }
                    }
                }
            }
        }
    }
}