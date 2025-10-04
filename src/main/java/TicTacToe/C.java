package TicTacToe;

public class C  implements B,A{
    @Override
    public void print() {
        B.super.print();
        A.super.print();
    }
}
