package Ludo;

import java.util.ArrayList;
import java.util.List;

public class Block {
    private final int blockId;
    private final List<Token> tokens;

    public Block(int blockId) {
        this.blockId = blockId;
        this.tokens = new ArrayList<>();
    }

    public void addToken(Token token) { tokens.add(token); }
    public void removeToken(Token token) { tokens.remove(token); }
    public List<Token> getTokens() { return tokens; }
}