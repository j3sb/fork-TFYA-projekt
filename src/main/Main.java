package main;

import main.window.Game;

import java.awt.*;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");

        Game frame = new Game();
        frame.pack();

        frame.setExtendedState(Frame.MAXIMIZED_BOTH); // maximize
        frame.setVisible(true);
    }
}