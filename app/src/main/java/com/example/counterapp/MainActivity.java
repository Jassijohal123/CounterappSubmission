package com.example.counterapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private int count = 0;
    private TextView tvCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvCount = findViewById(R.id.tvCount);
        Button btnToast = findViewById(R.id.btnToast);
        Button btnCount = findViewById(R.id.btnCount);
        Button btnRandom = findViewById(R.id.btnRandom);

        btnCount.setOnClickListener(v -> {
            count++;
            tvCount.setText(String.valueOf(count));
        });

        btnRandom.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RandomActivity.class);
            intent.putExtra("maxCount", count);
            startActivity(intent);
        });

        btnToast.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this, "Current count: " + count, Toast.LENGTH_SHORT).show();
        });

    }
}