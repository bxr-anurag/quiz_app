package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapp.databinding.ActivityQuizBinding
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class QuizActivity : AppCompatActivity() {
    val db = Firebase.firestore
    private lateinit var binding: ActivityQuizBinding
    private lateinit var list: ArrayList<QuestionModel>
    private var count: Int = 0
    private var score = 0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)
        list = ArrayList<QuestionModel>()

        Firebase.firestore.collection("quiz")
            .get().addOnSuccessListener { doct ->
                list.clear()
                for (i in doct.documents) {

                    val questionModel = i.toObject(QuestionModel::class.java)
                    list.add(questionModel!!)
                }

                binding.question.setText(list.get(0).question)
                binding.option1.setText(list.get(0).option1)
                binding.option2.setText(list.get(0).option2)
                binding.option3.setText(list.get(0).option3)
                binding.option4.setText(list.get(0).option4)


            }

//        list.add(QuestionModel("who is the PM of india", "modi", "rahul", "kejriwal", "anurag", "anurag"))
//        list.add(QuestionModel("who is the PM of india", "keju", "rahul", "modi", "anurag", "anurag"))
//        list.add(QuestionModel("who is the PM of india", "modi","rahul","kejriwal","anurag","anurag"))
//        list.add(QuestionModel("who is the PM of india", "keju", "rahul", "modi", "anurag", "anurag"))

        binding.option1.setOnClickListener {
            nextData(binding.option1.text.toString())//jis button pr click ho-ga to ush ka text age send hoga ab
        }
        binding.option2.setOnClickListener {
            nextData(binding.option2.text.toString())
        }
        binding.option3.setOnClickListener {
            nextData(binding.option3.text.toString())
        }
        binding.option4.setOnClickListener {
            nextData(binding.option4.text.toString())
        }
    }

    private fun nextData(i: String) {
        if (count < list.size) {
            if (list.get(count).ans.equals(i)) {
                score++
            }

        }

        count++
        if (count >= list.size) {
            val intent = Intent(this, ScoreActivity::class.java)
            intent.putExtra("SCORE", score)
            startActivities(arrayOf(intent))
            finish()
        } else {//button click pr next question aye
            binding.question.setText(list.get(count).question)
            binding.option1.setText(list.get(count).option1)
            binding.option2.setText(list.get(count).option2)
            binding.option3.setText(list.get(count).option3)
            binding.option4.setText(list.get(count).option4)
        }
    }
}