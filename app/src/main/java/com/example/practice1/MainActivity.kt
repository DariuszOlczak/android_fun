package com.example.practice1

import android.os.Bundle
import android.content.Intent;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState);
        // Setting main layout at display
        setContentView(R.layout.activity_main);

        // Goal Button
        val goalButton = findViewById<Button>(R.id.goalButton);
        goalButton.setOnClickListener{
                //Create intent to open goal activity
                val intent = Intent(this, GoalActivity::class.java);
                // Start activity
                startActivity(intent);

        };

        // Achieved Button
        val achievedButton = findViewById<Button>(R.id.achievedButton);
        achievedButton.setOnClickListener{
                // Create intent
                val intent = Intent(this, AchievedActivity::class.java);
                startActivity(intent);

        };

    }
}
