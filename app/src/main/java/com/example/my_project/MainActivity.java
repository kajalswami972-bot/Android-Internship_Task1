package com.example.my_project;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private int count = 0;
    private String loggedInUser = ""; // Naam save karne ke liye

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

<<<<<<< Updated upstream
        // to link UI elements
=======
        loggedInUser = getIntent().getStringExtra("USER_NAME");
>>>>>>> Stashed changes
        TextView textViewCounter = findViewById(R.id.textViewCounter);
        textViewCounter.setText("Hello " + loggedInUser);

        Button buttonIncrement = findViewById(R.id.buttonIncrement);
        Button buttonReset = findViewById(R.id.buttonReset);

<<<<<<< Updated upstream
        // Increment logic
=======
>>>>>>> Stashed changes
        buttonIncrement.setOnClickListener(v -> {
            count++;
            textViewCounter.setText("Count: " + count);
        });

        // Reset logic
        buttonReset.setOnClickListener(v -> {
            count = 0;
<<<<<<< Updated upstream
            textViewCounter.setText(String.valueOf(count));
=======
            textViewCounter.setText("Hello " + loggedInUser);
        });

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        ApiService apiService = retrofit.create(ApiService.class);

        buttonFetch.setOnClickListener(v -> {
            apiService.getUser().enqueue(new Callback<User>() {
                @Override
                public void onResponse(Call<User> call, Response<User> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        // Naam ke saath API data dikhayein
                        textViewCounter.setText("Stop!");
                    }
                }
                @Override
                public void onFailure(Call<User> call, Throwable t) {
                    textViewCounter.setText("Error loading data");
                }
            });
>>>>>>> Stashed changes
        });
    }
}