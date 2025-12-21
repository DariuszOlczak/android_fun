package com.example.practice1;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class CalloriesManual extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Load screen layout
        setContentView(R.layout.activity_add_callories_manually);

        // Find back button
        Button backButton = findViewById(R.id.backButton2);

        // Set click listener
        backButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                finish();
            }

        });
    }
}
