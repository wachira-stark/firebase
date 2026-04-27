package com.wachira.firebasebackend.data

import com.wachira.firebasebackend.models.FootballResponse
import com.wachira.firebasebackend.models.StandingResponse
import com.wachira.firebasebackend.models.TeamResponse
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path
import java.util.concurrent.TimeUnit

interface FootballApiService {
    @GET("v4/teams/{id}")
    suspend fun getTeam(
        @Path("id") teamId: Int,
        @Header("X-Auth-Token") apiKey: String = "AUZIYQEJTpFLfZl9TxdRGCJvLrOZMACpcyRHlOFTPPLwB7wlDvCzM1Qb8oKWyW2hfo_wYJjsofQzNZXp-sTyLW3E9qyihBIa2GhJZXqmPzyLUtuDRJfFUfDIaOQsqyTOWMez4e5O9c-fb0p0dF2vbXFeJ29DinDFXXq_T0SgnHR_"
    ): TeamResponse

    @GET("v4/teams/{id}/matches")
    suspend fun getTeamMatches(
        @Path("id") teamId: Int,
        @Header("X-Auth-Token") apiKey: String = "AUZIYQEJTpFLfZl9TxdRGCJvLrOZMACpcyRHlOFTPPLwB7wlDvCzM1Qb8oKWyW2hfo_wYJjsofQzNZXp-sTyLW3E9qyihBIa2GhJZXqmPzyLUtuDRJfFUfDIaOQsqyTOWMez4e5O9c-fb0p0dF2vbXFeJ29DinDFXXq_T0SgnHR_"
    ): FootballResponse

    @GET("v4/competitions/PL/standings")
    suspend fun getStandings(
        @Header("X-Auth-Token") apiKey: String = "AUZIYQEJTpFLfZl9TxdRGCJvLrOZMACpcyRHlOFTPPLwB7wlDvCzM1Qb8oKWyW2hfo_wYJjsofQzNZXp-sTyLW3E9qyihBIa2GhJZXqmPzyLUtuDRJfFUfDIaOQsqyTOWMez4e5O9c-fb0p0dF2vbXFeJ29DinDFXXq_T0SgnHR_"
    ): StandingResponse

    companion object {
        private const val BASE_URL = "https://api.football-data.org/"

        fun create(): FootballApiService {
            val client = OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .build()

            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(FootballApiService::class.java)
        }
    }
}
