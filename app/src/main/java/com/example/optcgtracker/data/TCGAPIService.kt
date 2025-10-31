package com.example.optcgtracker.data

import retrofit2.http.GET


interface TCGApiService {
    @GET("/api/sets/OP-01/")
    suspend fun getSet01(): List<Cards>

    @GET("/api/sets/OP-02/")
    suspend fun getSet02(): List<Cards>

    @GET("/api/sets/OP-03/")
    suspend fun getSet03(): List<Cards>

    @GET("/api/sets/OP-04/")
    suspend fun getSet04(): List<Cards>

    @GET("/api/sets/OP-05/")
    suspend fun getSet05(): List<Cards>

    @GET("/api/sets/OP-06/")
    suspend fun getSet06(): List<Cards>

    @GET("/api/sets/OP-07/")
    suspend fun getSet07(): List<Cards>

    @GET("/api/sets/EB-01/")
    suspend fun getSetE01(): List<Cards>

    @GET("/api/sets/OP-08/")
    suspend fun getSet08(): List<Cards>

    @GET("/api/sets/OP-09/")
    suspend fun getSet09(): List<Cards>

    @GET("/api/sets/OP-10/")
    suspend fun getSet10(): List<Cards>

    @GET("/api/sets/OP-11/")
    suspend fun getSet11(): List<Cards>

    @GET("/api/sets/EB-02/")
    suspend fun getSetE02(): List<Cards>

    @GET("/api/sets/OP-12/")
    suspend fun getSet12(): List<Cards>

    @GET("/api/decks/ST-02/")
    suspend fun getSetPRB01(): List<Cards>
}

