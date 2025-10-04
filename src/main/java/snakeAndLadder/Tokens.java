package snakeAndLadder;

import snakeAndLadder.Enums.TokensType;

public class Tokens {
    private TokensType tokensType;
    public Tokens(TokensType tokensType){
        this.tokensType=tokensType;
    }

    public TokensType getTokens(int tokenId){
        return TokensType.getTokenById(tokenId);
    }


}

