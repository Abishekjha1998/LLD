package TicTacToe;

import java.util.Scanner;
import java.util.stream.IntStream;

public class Game {
    public static void main(String[] args) {
//        boolean playGame=true;
//        while(playGame) {
//            TicTacToeService ticTacToeService = new TicTacToeService();
//            ticTacToeService.playGame();
//            playGame =ticTacToeService.isRestart();
//        }
//        System.out.println("Thanks for playing game with us");
//        Scanner sc=new Scanner(System.in);
//        int n=sc.nextInt();
//        StringBuilder s = new StringBuilder();
//        while(n>0){
//            s.append(n % 2);
//            n/=2;
//        }
//        s.reverse().toString();
//        System.out.println(s);
        IntStream.range(1, 10).parallel().forEach(System.out::println);

    }

}
