package TicTacToe;

public enum Symbols {
    X(1,'X'), O(2,'O'), EMPTY(3,'_');
    private int symbolId;
    private char symbol;

     Symbols(int symbolId, char symbol) {
        this.symbol=symbol;
        this.symbolId=symbolId;
    }
    public char getSymbol(){return this.symbol;}
}
