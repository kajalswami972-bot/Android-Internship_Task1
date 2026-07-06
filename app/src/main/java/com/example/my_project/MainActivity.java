package com.example.my_project;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    private int counter = 0;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Views initialize
        tvResult = findViewById(R.id.tvResult);
        Button btnFetch = findViewById(R.id.btnFetch);
        Button btnIncrement = findViewById(R.id.btnIncrement);
        Button btnClear = findViewById(R.id.btnClear);

        // Login se aaya hua naam display karein
        String userName = getIntent().getStringExtra("USER_NAME");
        if (userName != null && !userName.isEmpty()) {
            tvResult.setText("Welcome, " + userName + "!");
        } else {
            tvResult.setText("System Ready");
        }

        // Retrofit Setup
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);

        // 1. Fetch Button
        btnFetch.setOnClickListener(v -> {
            tvResult.setText("Fetching...");
            apiService.getPosts().enqueue(new Callback<List<Post>>() {
                @Override
                public void onResponse(Call<List<Post>> call, Response<List<Post>> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        counter = response.body().get(0).getId();
                        tvResult.setText("Base Count: " + counter);
                    }
                }
                @Override
                public void onFailure(Call<List<Post>> call, Throwable t) {
                    tvResult.setText("Error: Connection Failed");
                }
            });
        });

        // 2. Increment Button
        btnIncrement.setOnClickListener(v -> {
            counter++;
            tvResult.setText("Current Count: " + counter);
        });

        // 3. Reset Button
        btnClear.setOnClickListener(v -> {
            counter = 0;
            tvResult.setText("Counter reset to zero");
        });
    }
}