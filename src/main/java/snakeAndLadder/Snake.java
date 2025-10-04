package snakeAndLadder;

public class Snake {
    private int head;
    private int tail;
    public Snake(int head, int tail){
        if (head <= tail) {
            throw new IllegalArgumentException(
                    "Invalid Snake: head (head) must be greater than tail (tail)"
            );
        }
        this.head=head;
        this.tail=tail;
    }
    public int getHead(){return head;}
    public int getTail(){return tail;}

}
