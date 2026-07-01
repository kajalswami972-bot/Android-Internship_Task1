package com.example.my_project;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {
    private int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView textViewCounter = findViewById(R.id.textViewCounter);
        Button buttonIncrement = findViewById(R.id.buttonIncrement);
        Button buttonReset = findViewById(R.id.buttonReset);
        Button buttonFetch = findViewById(R.id.buttonFetch);

        // Counter Logic
        buttonIncrement.setOnClickListener(v -> {
            count++;
            textViewCounter.setText(String.valueOf(count));
        });

        buttonReset.setOnClickListener(v -> {
            count = 0;
            textViewCounter.setText("0");
        });

        // API Setup
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);

        // API Fetch Logic
        buttonFetch.setOnClickListener(v -> {
            apiService.getUser().enqueue(new Callback<User>() {
                @Override
                public void onResponse(Call<User> call, Response<User> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        // User ka naam display hoga
                        textViewCounter.setText("Welcome: Kajal");
                    }
                }
                @Override
                public void onFailure(Call<User> call, Throwable t) {
                    textViewCounter.setText("Error loading data");
                }
            });
        });
    }
}