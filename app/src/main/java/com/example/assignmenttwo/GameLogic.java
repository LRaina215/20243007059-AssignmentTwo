package com.example.assignmenttwo;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

public class GameLogic {

    private static final long MOLE_DISPLAY_TIME = 1000;
    private static final long GAME_DURATION = 30000;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex = -1;
    private final Handler moleHandler = new Handler(Looper.getMainLooper());
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private final Random random = new Random();
    private final ArrayList<Mole> moles = new ArrayList<>();
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private boolean isGameRunning;
    private final Context context;

    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        scoreTextView = scoreText;
        timerTextView = timerText;

        for (int i = 0; i < moleViews.size(); i++) {
            Mole mole = new Mole(i, moleViews.get(i));
            moles.add(mole);
            mole.getImageView().setOnClickListener(view -> {
                if (isGameRunning && mole.isVisible()) {
                    // Hide it straight away so a second tap cannot score again.
                    hideMole();
                    currentScore++;
                    updateScoreText();
                }
            });
        }
    }

    public void startGame() {
        currentScore = 0;
        isGameRunning = true;
        updateScoreText();
        startTimer();
        startMoleLoop();
    }

    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                // Round up so the last second still shows 1.
                timeRemaining = (int) ((millisUntilFinished + 999) / 1000);
                timerTextView.setText("Time: " + timeRemaining);
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                timerTextView.setText("Time: 0");
                stopGame();

                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra("final_score", currentScore);
                context.startActivity(intent);
            }
        };
        gameTimer.start();
    }

    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                hideMole();
                int index = random.nextInt(moles.size());
                while (index == currentMoleIndex) {
                    index = random.nextInt(moles.size());
                }
                showMole(index);
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
        hideMole();
    }

    private void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    private void hideMole() {
        if (currentMoleIndex != -1) {
            moles.get(currentMoleIndex).setVisible(false);
        }
    }

    private void updateScoreText() {
        scoreTextView.setText("Score: " + currentScore);
    }

    public void stopGame() {
        if (!isGameRunning) {
            return;
        }
        isGameRunning = false;
        gameTimer.cancel();
        stopMoleLoop();
    }
}
