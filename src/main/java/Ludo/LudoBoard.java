package Ludo;


import java.util.ArrayList;
import java.util.List;

public class LudoBoard {
    private final List<Block> blocks;
    private final int size;

    public LudoBoard(int size) {
        this.size = size;
        this.blocks = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            blocks.add(new Block(i ));
        }
    }

    public Block getBlock(int id) { return blocks.get(id); }
    public int getSize() { return size; }
}

