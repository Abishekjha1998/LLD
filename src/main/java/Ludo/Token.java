package Ludo;


public class Token {
    private final TokenColor tokenColor;
    private int position;
    private final int tokenId;

    public Token(TokenColor tokenColor, int tokenId) {
        this.tokenColor = tokenColor;
        this.tokenId = tokenId;
        this.position = -1;
    }

    public TokenColor getTokensType() {
        return tokenColor;
    }

    public int getId() {
        return tokenId;
    }

    public TokenColor getColor() {
        return tokenColor;
    }

    public int getPosition() {
        return position;
    }

    public void move(int steps) {
        this.position += steps;
    }

    public boolean isFinished(int boardSize) {
        return position >= boardSize;
    }
}
