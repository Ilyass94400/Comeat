package com.ilyass.comeatapp

data class Utilisateur(
    val id: Int,
    val pseudo: String,
    val nom: String,
    val prenom: String,
    val email: String,
    val mdp: String
)
