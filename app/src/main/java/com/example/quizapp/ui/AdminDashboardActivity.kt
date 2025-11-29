package com.example.quizapp.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapp.databinding.ActivityAdminDashboardBinding
import com.example.quizapp.data.GenericResponse
import com.example.quizapp.data.UserListResponse
import com.example.quizapp.data.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AdminDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAddQuestion.setOnClickListener {
            addQuestion()
        }
        
        fetchUsers()
    }

    private fun addQuestion() {
        val question = binding.etQuestion.text.toString()
        val opt1 = binding.etOpt1.text.toString()
        val opt2 = binding.etOpt2.text.toString()
        val opt3 = binding.etOpt3.text.toString()
        val opt4 = binding.etOpt4.text.toString()
        val correct = binding.etCorrectOption.text.toString()

        if (question.isNotEmpty() && opt1.isNotEmpty() && correct.isNotEmpty()) {
            RetrofitClient.instance.addQuestion(
                question = question,
                opt1 = opt1,
                opt2 = opt2,
                opt3 = opt3,
                opt4 = opt4,
                correctOption = correct
            ).enqueue(object : Callback<GenericResponse> {
                override fun onResponse(call: Call<GenericResponse>, response: Response<GenericResponse>) {
                    if (response.isSuccessful && response.body()?.status == "success") {
                        Toast.makeText(this@AdminDashboardActivity, "Question Added", Toast.LENGTH_SHORT).show()
                        binding.etQuestion.text.clear()
                        binding.etOpt1.text.clear()
                        binding.etOpt2.text.clear()
                        binding.etOpt3.text.clear()
                        binding.etOpt4.text.clear()
                        binding.etCorrectOption.text.clear()
                    } else {
                        Toast.makeText(this@AdminDashboardActivity, "Failed to add question", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<GenericResponse>, t: Throwable) {
                    Toast.makeText(this@AdminDashboardActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }
    }
    
    private fun fetchUsers() {
        RetrofitClient.instance.getUsers().enqueue(object : Callback<UserListResponse> {
            override fun onResponse(call: Call<UserListResponse>, response: Response<UserListResponse>) {
                if (response.isSuccessful && response.body()?.status == "success") {
                    val users = response.body()?.users
                    val userText = users?.joinToString("\n") { "${it.name} (${it.email})" }
                    binding.tvUsersList.text = userText ?: "No users found"
                }
            }

            override fun onFailure(call: Call<UserListResponse>, t: Throwable) {
                binding.tvUsersList.text = "Error loading users"
            }
        })
    }
}
