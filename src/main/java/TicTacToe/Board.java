package TicTacToe;
import java.util.Scanner;

public class Board {
    private final int boardSize;
    private final Cell board[][];
    private int moveCount;

    public Board(int boardSize) {
        this.boardSize = boardSize;
        board = new Cell[boardSize][boardSize];
        this.moveCount = 0;
        initializeBoard();
    }

    public void initializeBoard() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                board[i][j] = new Cell(Symbols.EMPTY);
            }
        }
    }

    public GameStatus checkGameStatus(Symbols symbol, int row, int column) {
        if (checkCellFilled(row, column)) {
            board[row][column] = new Cell(symbol);
            moveCount++;

            GameStatus gameStatus = checkIfPlayerWin(row, column, symbol);
            if (gameStatus == GameStatus.IN_PROGRESS && moveCount == boardSize * boardSize) {
                return GameStatus.DRAW;
            }
            return gameStatus;
        }
        System.out.println("Please choose another cell, this cell is already taken.");
        return GameStatus.INVALID_BLOCK;
    }

    private GameStatus checkIfPlayerWin(int row, int column, Symbols symbol) {
        // check row
        boolean win = true;
        for (int j = 0; j < boardSize; j++) {
            if (board[row][j].getSymbol() != symbol) {
                win = false;
                break;
            }
        }
        if (win) return GameStatus.WIN;

        // check column
        win = true;
        for (int i = 0; i < boardSize; i++) {
            if (board[i][column].getSymbol() != symbol) {
                win = false;
                break;
            }
        }
        if (win) return GameStatus.WIN;

        // check main diagonal
        if (row == column) {
            win = true;
            for (int i = 0; i < boardSize; i++) {
                if (board[i][i].getSymbol() != symbol) {
                    win = false;
                    break;
                }
            }
            if (win) return GameStatus.WIN;
        }

        // check anti-diagonal
        if (row + column == boardSize - 1) {
            win = true;
            for (int i = 0; i < boardSize; i++) {
                if (board[i][boardSize - 1 - i].getSymbol() != symbol) {
                    win = false;
                    break;
                }
            }
            if (win) return GameStatus.WIN;
        }

        return GameStatus.IN_PROGRESS;
    }

    private boolean checkCellFilled(int row, int column) {
        return board[row][column].getSymbol() == Symbols.EMPTY;
    }

    public void printBoard() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                System.out.print(board[i][j].getSymbol().getSymbol() + " ");
            }
            System.out.println();
        }
    }
    public int getBoardSize(){return  this.boardSize;}
}

