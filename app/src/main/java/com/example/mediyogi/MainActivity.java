package com.example.mediyogi;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnBreathing = findViewById(R.id.btnBreathing);
        Button btnTimer = findViewById(R.id.btnTimer);

        btnBreathing.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, BreathingMenuActivity.class));
        });

        btnTimer.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, TimerActivity.class));
        });
    }
}
