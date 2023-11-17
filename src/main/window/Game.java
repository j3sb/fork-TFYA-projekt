package main.window;

import main.Particle;
import main.generics.Units;
import main.generics.Vector2D;

import javax.swing.*;
import java.awt.*;

public class Game extends JFrame {
    public Game() {
        setTitle("Whack A Mole");
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GameFragment gameFragment = new main.window.GameFragment();

        //sun
        gameFragment.addParticle(new Particle(0 * Units.m, 1000000 * Units.km, -1 * Units.C, 1.972e26 * Units.kg, new Vector2D(0 * Units.m / Units.s, 0 * Units.m / Units.s), 50 * Units.m, new Color(255, 255, 10)));
        // earth
        gameFragment.addParticle(new Particle(0 * Units.m, 0 * Units.m, -1 * Units.C, 5.972e24 * Units.kg, new Vector2D(-3000 * Units.m / Units.s, 0 * Units.m / Units.s), 50 * Units.m, new Color(255, 10, 255)));
        // moon
        gameFragment.addParticle(new Particle(0 * Units.m, -384400 * Units.km, 1 * Units.C, 7.348e22 * Units.kg, new Vector2D(2022 * Units.m / Units.s,0 * Units.m / Units.s), 30 * Units.m, new Color(5, 100, 255)));

        this.add(gameFragment);
    }
}
