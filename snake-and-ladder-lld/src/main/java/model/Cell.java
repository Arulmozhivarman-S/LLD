package model;

public class Cell {

    boolean isJump;
    int from, to;

    public Cell(boolean isJump, int from, int to){
        this.isJump = isJump;
        this.from = from;
        this.to = to;
    }

}
