package main;

import main.window.Game;

import java.awt.*;

// Physics class contains functions to calculate the force to be applied to a particle.
// Particle class contains the particle and some methods for the particle, including parts of the leapfrog algorithm.
// Vector2D class for vectors
// Game class contains the setup for the simulation
// Units class is incomplete but contains units for easier input of data for particles
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");

        Game frame = new Game();
        frame.pack();

        frame.setExtendedState(Frame.MAXIMIZED_BOTH); // maximize
        frame.setVisible(true);
    }
}