package com.example.mediyogi;


import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BreathingActivity extends AppCompatActivity {

    private TextView txtGuide, txtTitle;
    private Handler handler = new Handler();
    private int step = 0;

    private int inhaleTime, holdTime, exhaleTime;
    private String title;

    String[] guideSteps;
    int[] durations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_breathing);

        txtGuide = findViewById(R.id.txtGuide);
        txtTitle = findViewById(R.id.txtTitle);

        // Get values from intent
        inhaleTime = getIntent().getIntExtra("inhale", 4000);
        holdTime = getIntent().getIntExtra("hold", 0);
        exhaleTime = getIntent().getIntExtra("exhale", 4000);
        title = getIntent().getStringExtra("title");

        txtTitle.setText(title);

        // Build sequence based on hold time
        if (holdTime > 0) {
            guideSteps = new String[]{"Inhale...", "Hold...", "Exhale..."};
            durations = new int[]{inhaleTime, holdTime, exhaleTime};
        } else {
            guideSteps = new String[]{"Inhale...", "Exhale..."};
            durations = new int[]{inhaleTime, exhaleTime};
        }

        startBreathingCycle();
    }

    private void startBreathingCycle() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                txtGuide.setText(guideSteps[step]);

                // Animate breathing text (expand/contract)
                ObjectAnimator scaleX = ObjectAnimator.ofFloat(txtGuide, "scaleX", 1f, 1.5f, 1f);
                ObjectAnimator scaleY = ObjectAnimator.ofFloat(txtGuide, "scaleY", 1f, 1.5f, 1f);
                scaleX.setDuration(durations[step]);
                scaleY.setDuration(durations[step]);
                scaleX.start();
                scaleY.start();

                step = (step + 1) % guideSteps.length;
                startBreathingCycle();
            }
        }, durations[step]);
    }
}

