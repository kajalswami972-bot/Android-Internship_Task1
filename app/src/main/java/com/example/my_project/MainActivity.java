package com.example.my_project;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // to link UI elements
        TextView textViewCounter = findViewById(R.id.textViewCounter);
        Button buttonIncrement = findViewById(R.id.buttonIncrement);
        Button buttonReset = findViewById(R.id.buttonReset);

        // Increment logic
        buttonIncrement.setOnClickListener(v -> {
            count++;
            textViewCounter.setText(String.valueOf(count));
        });

        // Reset logic
        buttonReset.setOnClickListener(v -> {
            count = 0;
            textViewCounter.setText(String.valueOf(count));
        });
    }
}