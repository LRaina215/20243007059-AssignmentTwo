package com.example.assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PlayerActivity extends AppCompatActivity {

    public static final String EXTRA_FINAL_SCORE = "final_score";

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_player);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);
        leaderboardInstance = Leaderboard.getInstance();

        finalScore = getIntent().getIntExtra(EXTRA_FINAL_SCORE, 0);
        tv_playerscore.setText("Score: " + finalScore);
    }

    public void onclickSubmit(View view) {
        String name = et_playername.getText().toString().trim();
        if (name.isEmpty()) {
            et_playername.setError("Enter your name");
            return;
        }

        int avatar = getSelectedAvatar();
        if (avatar == 0) {
            Toast.makeText(this, "Choose an avatar colour", Toast.LENGTH_SHORT).show();
            return;
        }

        Player player = new Player(name, getDrawable(avatar), finalScore);
        leaderboardInstance.updateLeaderboard(player);

        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);
    }

    // Return the matching image resource, or 0 if no colour is selected.
    private int getSelectedAvatar() {
        int selected = rg_avatar.getCheckedRadioButtonId();
        if (selected == R.id.rb_grey) {
            return R.drawable.img_grey_mole;
        } else if (selected == R.id.rb_blue) {
            return R.drawable.img_blue_mole;
        } else if (selected == R.id.rb_orange) {
            return R.drawable.img_orange_mole;
        } else if (selected == R.id.rb_green) {
            return R.drawable.img_green_mole;
        } else if (selected == R.id.rb_purple) {
            return R.drawable.img_purple_mole;
        } else if (selected == R.id.rb_pink) {
            return R.drawable.img_pink_mole;
        }
        return 0;
    }
}
