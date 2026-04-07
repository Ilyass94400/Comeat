package com.ilyass.comeatapp

data class Repas(
    val id: Int,
    val date_repas: String,
    val heure_repas: String,
    val nb_couvert: Int,
    val specialite: String,
    val est_inscrit: Int
)