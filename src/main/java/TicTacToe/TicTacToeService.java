package TicTacToe;

import java.util.*;

public class TicTacToeService {
    Players A = new Players(Symbols.O, "B");
    Players B = new Players(Symbols.X, "A");
    Board board= new Board(3);


    public void playGame(){
        boolean turn= true;
        Scanner sc= new Scanner(System.in);
        board.initializeBoard();
        int size = board.getBoardSize();
        GameStatus gameStatus;
        Symbols symbols = Symbols.X;
        while(true){
            System.out.println("Enter the block number (1-" + (size * size) + "): ");
            int block = sc.nextInt();
            block--;

            if(block <0 || block >= size * size){
                System.out.println("Block is out of range please choose the block number (1-  " + (size * size) + "):");
                board.printBoard();
                continue;
            }
            gameStatus = board.checkGameStatus(symbols, block /size, block%size);
            if(gameStatus.equals(GameStatus.INVALID_BLOCK)) {
                board.printBoard();
                continue;
            }
            if(turn) {

                if(gameStatus.equals(GameStatus.WIN)) {
                    System.out.println("Player A wins the game");
                    board.printBoard();
                    break;
                }
                System.out.println("player A is playing");
                symbols= Symbols.O;
                turn=false;
            } else {

                if(gameStatus.equals(GameStatus.WIN)) {
                    System.out.println("Player B wins the game");
                    board.printBoard();
                }
                System.out.println("player B is playing");
                symbols= Symbols.X;
                turn=true;
            }
            Set<Integer> set =new HashSet();
            if(set.isEmpty())
            board.printBoard();
            if(gameStatus.equals(GameStatus.IN_PROGRESS))continue;
            else if (gameStatus.equals(GameStatus.DRAW)) {
                System.out.println("Game is tied no Result");
            }
        }
    }

    public boolean isRestart() {
        Scanner sc= new Scanner(System.in);
        while(true){
            System.out.println("If you want to restart the game Y/N : ");
            String choice = sc.next();
            if(Objects.equals(choice, "Y") || Objects.equals(choice, "y")) return  true;
            else if(Objects.equals(choice, "N") || Objects.equals(choice, "n")) return  false;
            else System.out.println("Please choose Y/N only");
        }
    }
}
