package TicTacToe;

public class Cell {
    private Symbols symbols;
    public Cell(Symbols symbols){this.symbols=symbols;}
    public Symbols getSymbol(){return this.symbols;}
    public void setSymbol(Symbols symbols){this.symbols=symbols;}
}
