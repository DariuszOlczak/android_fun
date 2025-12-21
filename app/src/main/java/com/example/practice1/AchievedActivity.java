package com.example.practice1;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class AchievedActivity extends AppCompatActivity{
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);

        // Load Achieved screen
        setContentView(R.layout.activity_set_achieved);

        // Find button
        Button backButton = findViewById(R.id.backButton);

        // Set click listener or button
        backButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                // go back to main screen
                finish();
            }
        });
    }

}
