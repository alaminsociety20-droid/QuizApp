package com.example.quizapp.data

import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface QuizApi {

    @GET("exec")
    fun loginUser(
        @Query("action") action: String = "login",
        @Query("email") email: String,
        @Query("password") password: String
    ): Call<LoginResponse>

    @GET("exec")
    fun loginAdmin(
        @Query("action") action: String = "adminLogin",
        @Query("email") email: String,
        @Query("password") password: String
    ): Call<LoginResponse>

    @POST("exec")
    @FormUrlEncoded
    fun registerUser(
        @Field("action") action: String = "register",
        @Field("name") name: String,
        @Field("email") email: String,
        @Field("phone") phone: String,
        @Field("password") password: String
    ): Call<GenericResponse>

    @GET("exec")
    fun getQuizzes(
        @Query("action") action: String = "getQuizzes"
    ): Call<QuestionListResponse>

    @POST("exec")
    @FormUrlEncoded
    fun addQuestion(
        @Field("action") action: String = "addQuestion",
        @Field("question") question: String,
        @Field("opt1") opt1: String,
        @Field("opt2") opt2: String,
        @Field("opt3") opt3: String,
        @Field("opt4") opt4: String,
        @Field("correct_option") correctOption: String,
        @Field("active") active: String = "active"
    ): Call<GenericResponse>

    @POST("exec")
    @FormUrlEncoded
    fun submitQuiz(
        @Field("action") action: String = "submitQuiz",
        @Field("user_id") userId: String,
        @Field("answers") answersJson: String
    ): Call<GenericResponse>
    
    @GET("exec")
    fun getUsers(
        @Query("action") action: String = "getUsers"
    ): Call<UserListResponse>
}
