package com.example.practice1;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class GoalActivity extends AppCompatActivity{
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);

        //Load goal screen layout
        setContentView(R.layout.activity_set_goal);

        //Find back button
        Button backButton = findViewById(R.id.backButton);

        //Set click listener
        backButton.setOnClickListener(new View.OnClickListener(){
          @Override
            public void onClick(View v){
              // Go back to main screen
              finish();
          }
        });
    }
}
