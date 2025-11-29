package com.example.quizapp.data

data class User(
    val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val status: String
)

data class LoginResponse(
    val status: String,
    val message: String?,
    val user: User?,
    val adminId: String?
)

data class Question(
    val q_id: String,
    val question: String,
    val opt1: String,
    val opt2: String,
    val opt3: String,
    val opt4: String,
    val correct_option: String
)

data class QuestionListResponse(
    val status: String,
    val questions: List<Question>
)

data class GenericResponse(
    val status: String,
    val message: String
)

data class AnswerSubmission(
    val q_id: String,
    val selected_option: String,
    val correct: Boolean
)

data class UserListResponse(
    val status: String,
    val users: List<User>
)
