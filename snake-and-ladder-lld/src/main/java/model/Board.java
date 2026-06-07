package model;

import java.util.concurrent.ThreadLocalRandom;

public class Board {

    int n;
    Cell[][] board;

    public Board(int n, int snake, int ladder){
        this.n = n;
        board = new Cell[n][n];

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                int tot = i*n+j;
                board[i][j] = new Cell(false, tot, tot);
            }
        }
        addSnakeAndLadder(snake, ladder);

    }
    public Cell getCell(int x, int y){
        if(x>=n || y>=n || x<0 || y<0) return null;
        return board[x][y];
    }
    public void addSnakeAndLadder(int snake, int ladder){

        while(snake>0){

            int from = ThreadLocalRandom.current().nextInt(1, n*n-1);
            int to = ThreadLocalRandom.current().nextInt(1, n*n-1);
            if(from<=to) continue;


            Cell c = new Cell(true, from, to);

            board[from/n][from%n] = c;
            snake--;
        }

        while(ladder>0){
            int from = ThreadLocalRandom.current().nextInt(1, n*n-1);
            int to = ThreadLocalRandom.current().nextInt(1, n*n-1);
            if(from>=to) continue;

            Cell c = new Cell(true, from, to);
            board[from/n][from%n] = c;
            ladder--;
        }
    }

}
