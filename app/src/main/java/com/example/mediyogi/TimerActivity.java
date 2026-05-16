package com.example.mediyogi;

import android.app.AlertDialog;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.NumberPicker;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class TimerActivity extends AppCompatActivity {

    private TextView txtTimer;
    private Button btnStart, btnReset, btnSetTime;
    private CountDownTimer countDownTimer;
    private boolean running = false;

    private long timeLeft = 600000; // default 10 minutes
    private long initialTime = 600000; // stores last set time

    private MediaPlayer mediaPlayer; // 🎵 meditation music

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timer);

        // find views
        txtTimer = findViewById(R.id.txtTimer);
        btnStart = findViewById(R.id.btnStart);
        btnReset = findViewById(R.id.btnReset);
        btnSetTime = findViewById(R.id.btnSetTime);

        updateTimerText();

        // start / pause button
        btnStart.setOnClickListener(v -> {
            if (running) {
                pauseTimer();
            } else {
                startTimer();
            }
        });

        // reset button
        btnReset.setOnClickListener(v -> resetTimer());

        // set time button
        btnSetTime.setOnClickListener(v -> showSetTimerDialog());
    }

    private void showSetTimerDialog() {
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_set_timer, null);

        NumberPicker pickerHours = dialogView.findViewById(R.id.pickerHours);
        NumberPicker pickerMinutes = dialogView.findViewById(R.id.pickerMinutes);
        NumberPicker pickerSeconds = dialogView.findViewById(R.id.pickerSeconds);

        // ranges
        pickerHours.setMinValue(0);
        pickerHours.setMaxValue(12);

        pickerMinutes.setMinValue(0);
        pickerMinutes.setMaxValue(59);

        pickerSeconds.setMinValue(0);
        pickerSeconds.setMaxValue(59);

        pickerHours.setWrapSelectorWheel(true);
        pickerMinutes.setWrapSelectorWheel(true);
        pickerSeconds.setWrapSelectorWheel(true);

        new AlertDialog.Builder(this)
                .setTitle("Set a Timer")
                .setView(dialogView)
                .setPositiveButton("OK", (dialog, which) -> {
                    int hours = pickerHours.getValue();
                    int minutes = pickerMinutes.getValue();
                    int seconds = pickerSeconds.getValue();

                    initialTime = (hours * 3600L + minutes * 60L + seconds) * 1000;
                    timeLeft = initialTime;
                    updateTimerText();
                })
                .setNegativeButton("Cancel", null)
                .create()
                .show();
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(timeLeft, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeft = millisUntilFinished;
                updateTimerText();
            }

            @Override
            public void onFinish() {
                running = false;
                btnStart.setText("Start");
                txtTimer.setText("Done!");
                stopMusic(); // stop when finished
            }
        }.start();

        running = true;
        btnStart.setText("Pause");
        startMusic(); // 🎵 start meditation music
    }

    private void pauseTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        running = false;
        btnStart.setText("Start");
        stopMusic(); // stop music on pause
    }

    private void resetTimer() {
        timeLeft = initialTime;
        updateTimerText();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        running = false;
        btnStart.setText("Start");
        stopMusic(); // stop music on reset
    }

    private void updateTimerText() {
        int hours = (int) (timeLeft / 1000) / 3600;
        int minutes = (int) ((timeLeft / 1000) % 3600) / 60;
        int seconds = (int) (timeLeft / 1000) % 60;

        String time = String.format("%02d:%02d:%02d", hours, minutes, seconds);
        txtTimer.setText(time);
    }

    // 🎵 start meditation music
    private void startMusic() {
        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer.create(this, R.raw.meditation_music); // your file in raw
            mediaPlayer.setLooping(true); // loop until user stops
        }
        mediaPlayer.start();
    }

    // 🎵 stop meditation music
    private void stopMusic() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopMusic(); // cleanup
    }
}
