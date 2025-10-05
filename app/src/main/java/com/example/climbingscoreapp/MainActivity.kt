package com.example.climbingscoreapp

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var score = 0
    private var hold = 0
    private var gameOver = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.d("ClimbingApp", "App started")

        if (savedInstanceState != null) {
            score = savedInstanceState.getInt("score", 0)
            hold = savedInstanceState.getInt("hold", 0)
            gameOver = savedInstanceState.getBoolean("gameOver", false)
        }

        val scoreText = findViewById<TextView>(R.id.scoreText)
        val holdText = findViewById<TextView>(R.id.holdText)
        val climbBtn = findViewById<Button>(R.id.climbBtn)
        val fallBtn = findViewById<Button>(R.id.fallBtn)
        val resetBtn = findViewById<Button>(R.id.resetBtn)

        updateUI(scoreText, holdText)

        climbBtn.setOnClickListener {
            if (!gameOver && hold < 9) {
                hold++
                score += when (hold) {
                    in 1..3 -> 1
                    in 4..6 -> 2
                    in 7..9 -> 3
                    else -> 0
                }

                Log.d("ClimbingApp", "Climbed to hold $hold, score = $score")

                if (hold == 9) {
                    gameOver = true
                    Log.d("ClimbingApp", "Reached top! Game over.")
                }
                updateUI(scoreText, holdText)
            }
        }

        fallBtn.setOnClickListener {
            if (hold > 0 && !gameOver) {
                score = (score - 3).coerceAtLeast(0)
                gameOver = true
                Log.d("ClimbingApp", "Fell down at hold $hold, score = $score")
                updateUI(scoreText, holdText)
            }
        }

        resetBtn.setOnClickListener {
            score = 0
            hold = 0
            gameOver = false
            Log.d("ClimbingApp", "Game reset")
            updateUI(scoreText, holdText)
        }
    }

    private fun updateUI(scoreText: TextView, holdText: TextView) {
        scoreText.text = getString(R.string.score_label, score)
        holdText.text = getString(R.string.hold_label, hold)

        val colorRes = when (hold) {
            in 1..3 -> R.color.blue_zone
            in 4..6 -> R.color.green_zone
            in 7..9 -> R.color.red_zone
            else -> R.color.black
        }
        scoreText.setTextColor(getColor(colorRes))
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("score", score)
        outState.putInt("hold", hold)
        outState.putBoolean("gameOver", gameOver)
    }
}