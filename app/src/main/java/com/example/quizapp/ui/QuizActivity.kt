package com.example.quizapp.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapp.databinding.ActivityQuizBinding
import com.example.quizapp.data.Question
import com.example.quizapp.data.QuestionListResponse
import com.example.quizapp.data.GenericResponse
import com.example.quizapp.data.AnswerSubmission
import com.example.quizapp.data.RetrofitClient
import com.google.gson.Gson
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class QuizActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQuizBinding
    private var questions: List<Question> = emptyList()
    private var currentQuestionIndex = 0
    private var userId: String? = null
    private val answers = mutableListOf<AnswerSubmission>()
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        userId = intent.getStringExtra("USER_ID")
        
        fetchQuestions()

        binding.btnNext.setOnClickListener {
            processAnswer()
        }
    }

    private fun fetchQuestions() {
        RetrofitClient.instance.getQuizzes().enqueue(object : Callback<QuestionListResponse> {
            override fun onResponse(call: Call<QuestionListResponse>, response: Response<QuestionListResponse>) {
                if (response.isSuccessful && response.body()?.status == "success") {
                    questions = response.body()?.questions ?: emptyList()
                    if (questions.isNotEmpty()) {
                        showQuestion()
                    } else {
                        Toast.makeText(this@QuizActivity, "No questions available", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                } else {
                    Toast.makeText(this@QuizActivity, "Failed to load questions", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }

            override fun onFailure(call: Call<QuestionListResponse>, t: Throwable) {
                Toast.makeText(this@QuizActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                finish()
            }
        })
    }

    private fun showQuestion() {
        if (currentQuestionIndex < questions.size) {
            val q = questions[currentQuestionIndex]
            binding.tvQuestionCount.text = "Question ${currentQuestionIndex + 1}/${questions.size}"
            binding.tvQuestion.text = q.question
            binding.rbOpt1.text = q.opt1
            binding.rbOpt2.text = q.opt2
            binding.rbOpt3.text = q.opt3
            binding.rbOpt4.text = q.opt4
            
            binding.rgOptions.clearCheck()
            binding.btnNext.text = if (currentQuestionIndex == questions.size - 1) "Submit" else "Next"
        }
    }

    private fun processAnswer() {
        val selectedId = binding.rgOptions.checkedRadioButtonId
        if (selectedId == -1) {
            Toast.makeText(this, "Please select an option", Toast.LENGTH_SHORT).show()
            return
        }

        val q = questions[currentQuestionIndex]
        var selectedOption = ""
        when (selectedId) {
            binding.rbOpt1.id -> selectedOption = "1" // Assuming options are 1,2,3,4 or text. Let's send text or index? 
            // The prompt says "Add 4 options", "Mark correct answer". 
            // Usually correct answer is stored as "1" or "Option 1". 
            // Let's assume the correct_option in sheet is "1", "2", "3", "4".
            // So we send "1", "2", "3", "4".
            binding.rbOpt1.id -> selectedOption = "1"
            binding.rbOpt2.id -> selectedOption = "2"
            binding.rbOpt3.id -> selectedOption = "3"
            binding.rbOpt4.id -> selectedOption = "4"
        }
        
        // Check correctness locally for score display, but also send to server
        val isCorrect = selectedOption == q.correct_option
        if (isCorrect) score++
        
        answers.add(AnswerSubmission(q.q_id, selectedOption, isCorrect))

        currentQuestionIndex++
        if (currentQuestionIndex < questions.size) {
            showQuestion()
        } else {
            submitResults()
        }
    }

    private fun submitResults() {
        val answersJson = Gson().toJson(answers)
        RetrofitClient.instance.submitQuiz(userId = userId ?: "", answersJson = answersJson)
            .enqueue(object : Callback<GenericResponse> {
                override fun onResponse(call: Call<GenericResponse>, response: Response<GenericResponse>) {
                    Toast.makeText(this@QuizActivity, "Quiz Completed! Score: $score/${questions.size}", Toast.LENGTH_LONG).show()
                    finish()
                }

                override fun onFailure(call: Call<GenericResponse>, t: Throwable) {
                    Toast.makeText(this@QuizActivity, "Submitted with error: ${t.message}", Toast.LENGTH_SHORT).show()
                    finish()
                }
            })
    }
}
