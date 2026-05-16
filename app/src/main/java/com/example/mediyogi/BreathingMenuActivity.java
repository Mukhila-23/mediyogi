package com.example.mediyogi;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class BreathingMenuActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_breathing_menu);

        Button btn478 = findViewById(R.id.btn478);
        Button btnBox = findViewById(R.id.btnBox);
        Button btnEqual = findViewById(R.id.btnEqual);

        btn478.setOnClickListener(v -> openBreathing(4000, 7000, 8000, "4-7-8 Breathing"));
        btnBox.setOnClickListener(v -> openBreathing(4000, 4000, 4000, "Box Breathing"));
        btnEqual.setOnClickListener(v -> openBreathing(5000, 0, 5000, "Equal Breathing"));
    }

    private void openBreathing(int inhale, int hold, int exhale, String title) {
        Intent intent = new Intent(this, BreathingActivity.class);
        intent.putExtra("inhale", inhale);
        intent.putExtra("hold", hold);
        intent.putExtra("exhale", exhale);
        intent.putExtra("title", title);
        startActivity(intent);
    }
}

