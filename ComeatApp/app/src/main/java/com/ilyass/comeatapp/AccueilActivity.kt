package com.ilyass.comeatapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AccueilActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {

                    // --- ÉTATS (STATES) ---
                    var listeRepas by remember { mutableStateOf(listOf<Repas>()) }
                    var searchQuery by remember { mutableStateOf("") }
                    val context = LocalContext.current
                    val idUserConnecte = 1 // ID de test

                    // --- FONCTION DE CHARGEMENT ---
                    fun chargerDonnees() {
                        RetrofitClient.instance.getTousLesRepas(idUserConnecte).enqueue(object : Callback<List<Repas>> {
                            override fun onResponse(call: Call<List<Repas>>, response: Response<List<Repas>>) {
                                if (response.isSuccessful) {
                                    listeRepas = response.body() ?: listOf()
                                }
                            }
                            override fun onFailure(call: Call<List<Repas>>, t: Throwable) {
                                Toast.makeText(context, "Erreur de connexion au serveur", Toast.LENGTH_SHORT).show()
                            }
                        })
                    }

                    // Charger au démarrage
                    LaunchedEffect(Unit) {
                        chargerDonnees()
                    }

                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Bienvenue sur Comeat",
                            style = MaterialTheme.typography.headlineMedium,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )

                        // --- BOUTONS DE NAVIGATION ---
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { context.startActivity(Intent(context, AjouterRepasActivity::class.java)) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Proposer +")
                            }

                            Button(
                                onClick = { context.startActivity(Intent(context, RepasActivity::class.java)) },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                            ) {
                                Text("Mes Inscriptions")
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // --- BARRE DE RECHERCHE ---
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            label = { Text("Rechercher une spécialité...") },
                            modifier = Modifier.fillMaxWidth(),
                            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                            singleLine = true
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // --- LISTE FILTRÉE ---
                        val listeFiltree = listeRepas.filter {
                            it.specialite.contains(searchQuery, ignoreCase = true)
                        }

                        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(listeFiltree) { repas ->
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(text = "🍴 ${repas.specialite}", style = MaterialTheme.typography.titleLarge)
                                        Text(text = "📅 Date : ${repas.date_repas}")
                                        Text(text = "⏰ Heure : ${repas.heure_repas}")
                                        Text(text = "👥 Places disponibles : ${repas.nb_couvert}")

                                        Spacer(modifier = Modifier.height(8.dp))

                                        // LOGIQUE DU BOUTON (Inscrit ou non)
                                        if (repas.est_inscrit == 1) {
                                            OutlinedButton(
                                                onClick = { Toast.makeText(context, "Désinscription bientôt disponible", Toast.LENGTH_SHORT).show() },
                                                modifier = Modifier.fillMaxWidth(),
                                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red)
                                            ) {
                                                Text("Se désinscrire")
                                            }
                                        } else {
                                            Button(
                                                onClick = {
                                                    RetrofitClient.instance.sinscrire(idUserConnecte, repas.id).enqueue(object : Callback<ResponseBody> {
                                                        override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>) {
                                                            if (response.isSuccessful) {
                                                                Toast.makeText(context, "Inscription réussie !", Toast.LENGTH_SHORT).show()
                                                                chargerDonnees() // Rafraîchissement immédiat
                                                            }
                                                        }
                                                        override fun onFailure(call: Call<ResponseBody>, t: Throwable) {}
                                                    })
                                                },
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Text("M'inscrire au repas")
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}