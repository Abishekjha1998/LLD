package snakeAndLadder;

public class Player {
    private String userName;
    private Integer position;
    private Tokens tokens;

    public Player(String userName, Integer position, Tokens tokens){
        this.userName = userName;
        this.position = 0;
        this.tokens=tokens;
    }
    public int getPosition(){return position;}
    public String getUserName(){return userName;}
    public Tokens getTokens(){return tokens;}
    public void setPosition(int position){
        this.position=position;
    }


}
