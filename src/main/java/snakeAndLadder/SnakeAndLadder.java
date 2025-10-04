package snakeAndLadder;

import java.util.Arrays;
import java.util.List;

import java.util.*;

public class SnakeAndLadder {
    List<Snake> snakes = Arrays.asList(
            new Snake(99, 54),
            new Snake(70, 55),
            new Snake(52, 42),
            new Snake(25, 2)
    );

    List<Ladder> ladders = Arrays.asList(
            new Ladder(6, 25),
            new Ladder(11, 40),
            new Ladder(60, 85),
            new Ladder(46, 90)
    );

    Board board = new Board(10, snakes, ladders);

    public void gameHandler() {
        Map<String, Integer> playerPositions = new LinkedHashMap<>();
        playerPositions.put("A", 1);
        playerPositions.put("B", 1);

        Dice dice = new Dice();
        boolean isGameFinished = false;
        String winner = "";

        while (!isGameFinished) {
            for (String player : playerPositions.keySet()) {
                int roll = dice.rollDice();
                System.out.println(player + " rolled: " + roll);

                int newPos = playerPositions.get(player) + roll;

                if (newPos > 100) {
                    // ignore move if overshoots
                    System.out.println(player + " overshoots, stays at " + playerPositions.get(player));
                } else {
                    newPos = board.getNewPosition(newPos);
                    playerPositions.put(player, newPos);
                }

                // Print board after move
                board.printBoardWithPlayers(playerPositions);
                System.out.println();

                if (newPos == 100) {
                    winner = player;
                    isGameFinished = true;
                    break;
                }
            }
        }

        System.out.println("Winner is: " + winner);
    }
}

