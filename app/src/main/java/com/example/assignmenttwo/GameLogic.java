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

/** Runs one round and sends the score to PlayerActivity when time runs out. */
public class GameLogic {

    private static final long MILLIS_PER_SECOND = 1000;
    private static final long MOLE_DISPLAY_TIME = MILLIS_PER_SECOND;
    private static final long GAME_DURATION = 30 * MILLIS_PER_SECOND;

    private final Context context;
    private final ArrayList<Mole> moles = new ArrayList<>();
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private final Random random = new Random();
    private final Handler moleHandler = new Handler(Looper.getMainLooper());

    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex = -1;
    private boolean isGameRunning;

    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        scoreTextView = scoreText;
        timerTextView = timerText;

        for (int i = 0; i < moleViews.size(); i++) {
            Mole mole = new Mole(i, moleViews.get(i));
            moles.add(mole);
            mole.getImageView().setOnClickListener(view -> hitMole(mole));
        }
    }

    private void hitMole(Mole mole) {
        if (isGameRunning && mole.isVisible()) {
            // Hide the mole immediately so a second tap cannot score again.
            hideMole();
            currentScore++;
            updateScoreText();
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
        gameTimer = new CountDownTimer(GAME_DURATION, MILLIS_PER_SECOND) {
            @Override
            public void onTick(long millisUntilFinished) {
                // Round up so the last second still shows 1.
                timeRemaining = (int) ((millisUntilFinished - 1) / MILLIS_PER_SECOND) + 1;
                timerTextView.setText("Time: " + timeRemaining);
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                timerTextView.setText("Time: 0");
                stopGame();

                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra(PlayerActivity.EXTRA_FINAL_SCORE, currentScore);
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

                // Pick a different hole so the player can see each move.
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
        // Both the timer and the activity can end the same round.
        if (!isGameRunning) {
            return;
        }
        isGameRunning = false;
        gameTimer.cancel();
        stopMoleLoop();
    }
}
