package com.example.counterapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class RandomActivity extends AppCompatActivity {

    private TextView tvRandom, tvMessage;
    private Button btnPrevious;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_random);

        tvRandom = findViewById(R.id.tvRandom);
        tvMessage = findViewById(R.id.tvMessage);
        btnPrevious = findViewById(R.id.btnPrevious);

        int maxCount = getIntent().getIntExtra("maxCount", 0);
        int randomNum = new Random().nextInt(maxCount + 1);

        tvRandom.setText(String.valueOf(randomNum));
        tvMessage.setText("Here is a random number between 0 and " + maxCount);

        btnPrevious.setOnClickListener(v -> {
            Intent intent = new Intent(RandomActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); // optional: avoid stacking
            startActivity(intent);
        });
    }
}