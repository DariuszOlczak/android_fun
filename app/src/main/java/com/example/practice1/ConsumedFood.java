package com.example.practice1;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ConsumedFood extends AppCompatActivity{

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        //Load screen layout
        setContentView(R.layout.activity_add_consumed_food);

        //Find (component) back button
        Button backButton = findViewById(R.id.backButton3);

        // Set click listener
        backButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                // Go Back to main screen
                finish();
            }
        });
    }
}
