package model;

import java.util.concurrent.ThreadLocalRandom;

public class Dice {

    int n;

    public Dice(int n){
        this.n = n;
    }

    public int throwDice(){

        int total = 0;
        int diceCount = 0;

        while(diceCount<n){
            total += ThreadLocalRandom.current().nextInt(1, n*n-1);
            diceCount++;
        }
        return total;
    }

}
