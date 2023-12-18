package main.window;

import main.Body;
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



        // Create three particles for demonstrative purposes
        // The electron orbits the proton, and some negatively charged particle goes through the orbit


        // negatively charged particle

        gameFragment.addParticle(new Particle(
                0 * Units.fm,
                -100 * Units.fm,
                -1 * Units.ev,
                1e-31 * Units.kg,
                //new Vector2D(1.4995e6 * Units.m / Units.s, 4.2e6 * Units.m / Units.s),
                new Vector2D(3.5e6 * Units.m / Units.s, 0 * Units.m / Units.s),
                20, new Color(0, 0, 255)));

        // positive
        gameFragment.addParticle(new Particle(
                0 * Units.fm,
                0 * Units.fm,
                1 * Units.ev,
                1e-31 * Units.kg,
                new Vector2D(-3.5e6 * Units.m / Units.s, 0 * Units.m / Units.s),
                20, new Color(255, 0, 0)));



        /*
        // negative
        gameFragment.addParticle(new Particle(
                0 * Units.fm,
                -100 * Units.fm,
                -1 * Units.ev,
                1e-31 * Units.kg,
                new Vector2D(2e6 * Units.m / Units.s, 0 * Units.m / Units.s),
                20, new Color(0, 0, 255)));

        // negatively charged particle

        gameFragment.addParticle(new Particle(
                -300 * Units.fm,
                -700 * Units.fm,
                -1 * Units.ev,
                1e-31 * Units.kg,
                //new Vector2D(1.4995e6 * Units.m / Units.s, 4.2e6 * Units.m / Units.s),
                new Vector2D(1.52e6 * Units.m / Units.s, 4.2e6 * Units.m / Units.s),
                20, new Color(0, 0, 255)));

        // positive
        gameFragment.addParticle(new Particle(
                0 * Units.fm,
                0 * Units.fm,
                1 * Units.ev,
                1e-31 * Units.kg,
                new Vector2D(-2e6 * Units.m / Units.s, 0 * Units.m / Units.s),
                20, new Color(255, 0, 0)));


         */





        /*
        // negative
        gameFragment.addParticle(new Particle(
                0 * Units.fm,
                -100 * Units.fm,
                -1 * Units.ev,
                1e-31 * Units.kg,
                new Vector2D(2e6 * Units.m / Units.s, 0 * Units.m / Units.s),
                20, new Color(0, 0, 255)));

        // negatively charged particle

        gameFragment.addParticle(new Particle(
                -300 * Units.fm,
                -700 * Units.fm,
                -1 * Units.ev,
                1e-31 * Units.kg,
                new Vector2D(2.3e6 * Units.m / Units.s, 4.4e6 * Units.m / Units.s),
                20, new Color(0, 0, 255)));

        // positive
        gameFragment.addParticle(new Particle(
                0 * Units.fm,
                0 * Units.fm,
                1 * Units.ev,
                1e-31 * Units.kg,
                new Vector2D(-2e6 * Units.m / Units.s, 0 * Units.m / Units.s),
                20, new Color(255, 0, 0)));
        // positive

        gameFragment.addParticle(new Particle(
                480 * Units.fm,
                400 * Units.fm,
                1 * Units.ev,
                1e-31 * Units.kg,
                new Vector2D(0 * Units.m / Units.s, 0 * Units.m / Units.s),
                20, new Color(255, 0, 0)));


         */


        // we tested our code using planets and gravity instead of charged particles, ignore this setup for the peer review
        // sun
        // gameFragment.addParticle(new Particle(0 * Units.m, 1000000 * Units.km, -1 * Units.C, 1.972e26 * Units.kg, new Vector2D(0 * Units.m / Units.s, 0 * Units.m / Units.s), 50 * Units.m, new Color(255, 255, 10)));
        // earth
        //gameFragment.addParticle(new Particle(0 * Units.m, 0 * Units.m, -1 * Units.C, 5.972e24 * Units.kg, new Vector2D(0 * Units.m / Units.s, 0 * Units.m / Units.s), 50 * Units.m, new Color(255, 10, 255)));
        // moon
        //gameFragment.addParticle(new Particle(0 * Units.m, -363000 * Units.km, 1 * Units.C, 7.348e22 * Units.kg, new Vector2D(0.966 * Units.km / Units.s, 0 * Units.m / Units.s), 30 * Units.m, new Color(5, 100, 255)));


        /*
        // Ignore Body class for the peer review
        gameFragment.addBody(new Body(
                2*384400 * Units.km, 0 * Units.km,
                1 * Units.C, 7.348e21 * Units.kg,
                new Vector2D(2000 * Units.m / Units.s, 2000 * Units.m / Units.s),
                70 * Units.m, new Color(22, 255, 5),
                1 * Units.rad,
                0.1 * Units.rad / Units.s,
                2 * Units.kg * Units.m * Units.m,
                new Vector2D(10, 10)
        ));
        */

        this.add(gameFragment);
    }
}
