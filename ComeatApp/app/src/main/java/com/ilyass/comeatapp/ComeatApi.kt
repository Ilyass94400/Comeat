package com.ilyass.comeatapp

import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ComeatApi {

    @GET("login.php")
    fun login(
        @Query("email") email: String,
        @Query("mdp") mdp: String
    ): Call<Utilisateur>

    @GET("get_repas.php")
    fun getTousLesRepas(): Call<List<Repas>>

    @FormUrlEncoded
    @POST("add_repas.php")
    fun ajouterRepas(
        @Field("date_repas") date: String,
        @Field("heure_repas") heure: String,
        @Field("nb_couvert") couverts: Int,
        @Field("id_specialite") idSpec: Int
    ): Call<okhttp3.ResponseBody>

    @FormUrlEncoded
    @POST("sinscrire_repas.php")
    fun sinscrire(
        @Field("id_utilisateur") idUser: Int,
        @Field("id_repas") idRepas: Int
    ): Call<okhttp3.ResponseBody>

    @GET("get_repas.php")
    fun getTousLesRepas(@Query("id_utilisateur") idUser: Int): Call<List<Repas>>

    @GET("get_mes_participations.php")
    fun getMesParticipations(@Query("id_utilisateur") idUser: Int): Call<List<Repas>>
}
