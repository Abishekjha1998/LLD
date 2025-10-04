package TicTacToe;

public class Players {
    private String name;
    private Symbols symbols;

    public Players(Symbols symbols, String name){
        this.name=name;
        this.symbols=symbols;
    }
    public String getName(){return this.name;}
    public Symbols getSymbol(){return this.symbols;}
}
