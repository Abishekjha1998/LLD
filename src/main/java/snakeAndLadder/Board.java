package snakeAndLadder;

import java.util.*;

public class Board {
    private int size;
    private List<Snake> snakeList;
    private List<Ladder> ladderList;
    private int[][] grid; // stores board cell numbers
    private Map<Integer, Integer> snakeMap;
    private Map<Integer, Integer> ladderMap;

    public Board(int size, List<Snake> snakes, List<Ladder> ladders) {
        if (size > 20) {
            throw new RuntimeException("Board size cannot be more than 20");
        }
        this.size = size;
        this.snakeList = snakes;
        this.ladderList = ladders;
        this.grid = new int[size][size];
        this.snakeMap = new HashMap<>();
        this.ladderMap = new HashMap<>();

        // Store snake positions in a map for quick lookup
        for (Snake snake : snakes) {
            snakeMap.put(snake.getHead(), snake.getTail());
        }

        // Store ladder positions in a map for quick lookup
        for (Ladder ladder : ladders) {
            ladderMap.put(ladder.getStart(), ladder.getEnd());
        }

        createNumberGrid();
    }

    // Fill the grid with numbers in snake-like pattern
    private void createNumberGrid() {
        int num = size * size;
        boolean leftToRight = true;

        for (int r = 0; r < size; r++) {
            if (leftToRight) {
                for (int c = 0; c < size; c++) {
                    grid[r][c] = num--;
                }
            } else {
                for (int c = size - 1; c >= 0; c--) {
                    grid[r][c] = num--;
                }
            }
            leftToRight = !leftToRight;
        }
    }

    // Get new position after snake/ladder check
    public int getNewPosition(int position) {
        if (snakeMap.containsKey(position)) {
            System.out.println("Oh no! Snake from " + position + " to " + snakeMap.get(position));
            return snakeMap.get(position);
        } else if (ladderMap.containsKey(position)) {
            System.out.println("Yay! Ladder from " + position + " to " + ladderMap.get(position));
            return ladderMap.get(position);
        }
        return position;
    }


    // Print board with players shown
    public void printBoardWithPlayers(Map<String, Integer> playerPositions) {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int cellValue = grid[r][c];
                String playerHere = "";

                for (Map.Entry<String, Integer> entry : playerPositions.entrySet()) {
                    if (entry.getValue() == cellValue) {
                        playerHere += entry.getKey();
                    }
                }

                if (!playerHere.isEmpty()) {
                    System.out.printf("%-4s", playerHere);
                } else if (snakeMap.containsKey(cellValue)) {
                    System.out.printf("S%-3d", snakeMap.get(cellValue));
                } else if (ladderMap.containsKey(cellValue)) {
                    System.out.printf("L%-3d", ladderMap.get(cellValue));
                } else {
                    System.out.printf("%-4d", cellValue);
                }
            }
            System.out.println();
        }
    }
}
