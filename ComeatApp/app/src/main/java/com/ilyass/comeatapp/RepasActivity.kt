package com.ilyass.comeatapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class RepasActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    var mesParticipations by remember { mutableStateOf(listOf<Repas>()) }

                    // On charge uniquement MES repas au démarrage
                    LaunchedEffect(Unit) {
                        RetrofitClient.instance.getMesParticipations(1).enqueue(object : retrofit2.Callback<List<Repas>> {
                            override fun onResponse(call: retrofit2.Call<List<Repas>>, response: retrofit2.Response<List<Repas>>) {
                                if (response.isSuccessful) mesParticipations = response.body() ?: listOf()
                            }
                            override fun onFailure(call: retrofit2.Call<List<Repas>>, t: Throwable) {}
                        })
                    }

                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Mes Participations", style = MaterialTheme.typography.headlineMedium)
                        Spacer(modifier = Modifier.height(16.dp))

                        LazyColumn {
                            items(mesParticipations) { repas ->
                                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text("🍴 ${repas.specialite}", style = MaterialTheme.typography.titleMedium)
                                        Text("📅 Date : ${repas.date_repas}")
                                        Text("⏰ Heure : ${repas.heure_repas}")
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