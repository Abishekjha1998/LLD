package snakeAndLadder;

public class Ladder {
    private int start;
    private int end;

    public Ladder(int start, int end){
        if(end<= start){
            throw new RuntimeException("Invalid ladder: start must be smaller than end");
        }
        this.start=start;
        this.end=end;
    }
    public int getStart(){return start;}
    public int getEnd(){return end;}
}
