package org.example;

import model.Game;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Game g = new Game(10, 3, 2, 3, 2);
        g.startGame();

    }
}