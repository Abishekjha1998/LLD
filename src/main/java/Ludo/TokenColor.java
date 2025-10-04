package Ludo;

import snakeAndLadder.Enums.TokensType;

public enum TokenColor {
    GREEN(1,"Green"),
    RED(2,"Red"),
    BLUE(3,"Blue"),
    YELLOW(4,"Yellow");
    private int tokenId;
    private String tokenName;

    TokenColor(int tokenId, String tokenName) {
        this.tokenId=tokenId;
        this.tokenName=tokenName;
    }

    public int getTokenId(){
        return tokenId;
    }
    public String getTokenName(){
        return tokenName;
    }
    public static TokenColor getTokenById(int id){
        for(TokenColor tokenColor: TokenColor.values()){
            if(tokenColor.tokenId == id) return tokenColor;
        }
        return null;
    }
}
