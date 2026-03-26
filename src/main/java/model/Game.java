package model;

import java.util.Deque;
import java.util.LinkedList;

public class Game {

    Board board;
    Deque<Player> players;
    Player winner;
    int diceCount;
    int n;

    public Game(int n, int playersCount, int snake, int ladder, int diceCount){
        this.n = n;
        board = new Board(n, snake, ladder);
        this.diceCount = diceCount;
        players = new LinkedList<>();
        for(int i=0; i<playersCount; i++){
            players.add(new Player(i));
        }
    }

    public void startGame(){
        Dice dice = new Dice(diceCount);

        while (winner == null){

            Player curPlayer = players.pollFirst();
            players.add(curPlayer);

            if(curPlayer==null) return;
            int curPosition = curPlayer.curPosition;

            int val = dice.throwDice();

            int newPostion = curPosition+val;
            int x = newPostion/n, y = newPostion%n;

            Cell c = board.getCell(x, y);
            if(c.isJump){
                System.out.println("Moving from "+c.from+" to "+c.to);
                newPostion = c.to;
            }
            curPlayer.curPosition = newPostion;
            System.out.println("Player id "+curPlayer.getId()+ " moved to "+newPostion);

            if(newPostion>=n*n-1){
                System.out.println("Winner is id no " + curPlayer.id);
                winner = curPlayer;
            }
        }

    }



}
