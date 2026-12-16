package com.example.assignmenttwo;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_leaderboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        showScores();
    }

    private void showScores() {
        // The same index in each array belongs to one row.
        int[] avatarIds = {R.id.iv_leaderboard_avatar1, R.id.iv_leaderboard_avatar2,
                R.id.iv_leaderboard_avatar3, R.id.iv_leaderboard_avatar4, R.id.iv_leaderboard_avatar5};
        int[] nameIds = {R.id.tv_leaderboard_name1, R.id.tv_leaderboard_name2,
                R.id.tv_leaderboard_name3, R.id.tv_leaderboard_name4, R.id.tv_leaderboard_name5};
        int[] scoreIds = {R.id.tv_leaderboard_score1, R.id.tv_leaderboard_score2,
                R.id.tv_leaderboard_score3, R.id.tv_leaderboard_score4, R.id.tv_leaderboard_score5};

        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            ImageView avatar = findViewById(avatarIds[i]);
            TextView name = findViewById(nameIds[i]);
            TextView score = findViewById(scoreIds[i]);

            avatar.setImageDrawable(player.getPlayerAvatar());
            name.setText(player.getPlayerName() + " scored:");
            score.setText(String.valueOf(player.getPlayerScore()));
        }
    }
}
