package com.example.assignmenttwo;

import java.util.ArrayList;

/** Both activities share one top-five list while the app is running. */
public class Leaderboard {

    private static final int MAX_LEADERBOARD_SIZE = 5;
    private static Leaderboard leaderboardInstance;
    private final ArrayList<Player> leaderboard = new ArrayList<>();

    private Leaderboard() {
    }

    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    public void updateLeaderboard(Player newPlayer) {
        // Keep earlier entries ahead when two scores are equal.
        int position = 0;
        while (position < leaderboard.size()
                && leaderboard.get(position).getPlayerScore() >= newPlayer.getPlayerScore()) {
            position++;
        }
        leaderboard.add(position, newPlayer);

        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(MAX_LEADERBOARD_SIZE);
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}
