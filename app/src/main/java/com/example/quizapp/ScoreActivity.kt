package com.example.quizapp

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.postDelayed
import com.example.quizapp.databinding.ActivityScoreBinding

class ScoreActivity : AppCompatActivity() {
    private lateinit var binding: ActivityScoreBinding

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScoreBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.score.setText("congrats !!! your score is ")
        binding.score1.setText("${intent.getIntExtra("SCORE", 0)}/9")

        binding.start.setOnClickListener {
            Handler(Looper.getMainLooper()).postDelayed(2000) {
                val intent = Intent(this, QuizActivity::class.java)
                startActivities(arrayOf(intent))
                finish()
            }
        }


    }
}