package main;

import main.generics.Point2D;
import main.generics.Units;
import main.generics.Vector2D;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class Physics {

    final double K = 1 / (4 * Math.PI *  8.8541878128e-12);
    final double G = 6.674e-11 * Units.m * Units.m * Units.m / Units.kg / Units.s / Units.s;

    int ticksElapsed = 0;

    private final static int ONE_SECOND = 1000; // ms
    private final static int FPS = 60;
    private final static int FRAME_TIME = ONE_SECOND / FPS; // milliseconds

    private final static double DT = 1 * Units.h;

    private ArrayList<TickListener> tickListeners = new ArrayList<>();

    private ArrayList<Particle> particles = new ArrayList<>();
    private ArrayList<Body> bodies = new ArrayList<>();

    Vector2D spring(double k, double x0, Point2D A, Point2D B){
        double delta_x = x0 - A.distance(B);

        return A.dir(B).scale(k * delta_x);
    }

    Vector2D coulomb(Particle A, Particle B){
        return B.dir(A).scale(K * A.getCharge() * B.getCharge() / A.distanceSq(B));
    }

    Vector2D gravity(Particle A, Particle B){
        return A.dir(B).scale(G * A.getMass() * B.getMass() / A.distanceSq(B));
    }

    void runTimeStep() {
        ticksElapsed++;
        for (Particle pa : particles) {
            pa.resetForce();
            for(Particle pb: particles) {
                if(pa != pb) {
//                    main.generics.Vector2D cForce = coulomb(pa, pb).scale(DT);
//                    pa.addForce(cForce);
                    Vector2D gForce = gravity(pa, pb);
                    pa.addForce((gForce));
                }
            }
        }

//        for(Body b: bodies){
//            b.resetTroque();
//            // for each non central force
//        }

        // apply spring forces

        for(Particle p: particles){
            p.updatePosition(DT);
        }

        for(var notifier: tickListeners){
            notifier.notifyTick();
        }
    }


    public void start(){
        final Action tick = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                runTimeStep();
            }
        };

        Timer tickTimer = new Timer(FRAME_TIME, tick);
        tickTimer.setCoalesce(true);
        tickTimer.start();
    }

    public void addTickListener(TickListener tickListener){
        tickListeners.add(tickListener);
    }

    public void addParticle(Particle p){
        particles.add(p);
    }
    public void addBody(Body b){
        particles.add(b);
        bodies.add(b);
    }


//    main.generics.Vector2D lorentz(main.Particle A, main.generics.Vector2D B){
//        return A.cross(B).scale(A.getCharge());
//    }
}
