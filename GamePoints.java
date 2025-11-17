package com.codegnan.oopexamples;

import java.util.*;

public class GamePoints {

    // Static method: awards 10 points per game
    public static int calculateTotalPoints(int games) {
        if (games < 0) return 0;

        int points = games * 10;

        // Cap at 10000
        if (points > 10000) {
            points = 10000;
        }

        return points;
    }

    // Non-static method: awards according to game type
    public int calculateGameTypePoints(int games, String gameType) {
        if (games < 0 || gameType == null) return 0;

        int points = 0;

        if (gameType.equalsIgnoreCase("puzzle")) {
            points = games * 15;
        } else if (gameType.equalsIgnoreCase("action")) {
            points = games * 20;
        } else {
            return 0; // invalid game type
        }

        // Cap at 10000
        if (points > 10000) {
            points = 10000;
        }

        return points;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalGames = sc.nextInt();   // for static method
        int games = sc.nextInt();        // for instance method
        String gameType = sc.next();     // puzzle or action

        // Call static method
        int staticPoints = calculateTotalPoints(totalGames);

        // Create object to call instance method
        GamePoints gp = new GamePoints();
        int instancePoints = gp.calculateGameTypePoints(games, gameType);

        // Output
        System.out.println(staticPoints + " " + instancePoints);
    }
}
