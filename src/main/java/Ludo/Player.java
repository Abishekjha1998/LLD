package Ludo;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private final String name;
    private final List<Token> tokenList;
    private final TokenColor tokenColor;

    public Player(String name, TokenColor tokenColor, int numberOfTokens) {
        this.name = name;
        this.tokenColor = tokenColor;
        this.tokenList = new ArrayList<>();
        for (int i = 0; i < numberOfTokens; i++) {
            this.tokenList.add(new Token(tokenColor, i));
        }
    }


    public String getName() {
        return name;
    }

    public TokenColor getColor() {
        return tokenColor;
    }

    public List<Token> getTokens() {
        return tokenList;
    }

    public boolean hasWon() {
        for (Token token : tokenList) {
            if (!token.isFinished(51)) return false;
        }
        System.out.println("Congratulations Player : " + this.name + " won the game");
        return true;
    }
}
