package snakeAndLadder.Enums;

public enum TokensType {
    GREEN(1,"Green"),
    RED(2,"Red"),
    BLUE(3,"Blue"),
    YELLOW(4,"Yellow");
    private int tokenId;
    private String tokenName;

    TokensType(int tokenId, String tokenName) {
        this.tokenId=tokenId;
        this.tokenName=tokenName;
    }

    public int getTokenId(){
        return tokenId;
    }
    public String getTokenName(){
        return tokenName;
    }
    public static TokensType getTokenById(int id){
        for(TokensType tokensType: TokensType.values()){
            if(tokensType.tokenId == id) return tokensType;
        }
        return null;
    }


}
