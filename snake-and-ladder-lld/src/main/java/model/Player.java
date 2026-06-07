package model;

public class Player {

    int id;
    int curPosition;

    public Player(int id){
        this.id = id;
        curPosition = 1;
    }

    public int getId() {
        return id;
    }
}
