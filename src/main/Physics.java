package main;

import main.generics.Point2D;
import main.generics.Units;
import main.generics.Vector2D;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class Physics {

    // Constants for calculating forces
    final double K = 1 / (4 * Math.PI *  8.8541878128e-12);

    // Testing only
    final double G = 6.674e-11 * Units.m * Units.m * Units.m / Units.kg / Units.s / Units.s;

    // Debug
    int ticksElapsed = 0;

    private final static int ONE_SECOND = 1000; // ms
    private final static int FPS = 60;
    private final static int FRAME_TIME = ONE_SECOND / FPS; // milliseconds

    // Real world duration of each tick
    // private final static double DT = 1e-12 * Units.s;
    private final static double DT = 1e-18 * Units.s;

    // List of objects observing when a tick occurs
    private ArrayList<TickListener> tickListeners = new ArrayList<>();

    // List of all particles in the simulation
    private ArrayList<Particle> particles = new ArrayList<>();

    // Peer review: ignore this
    private ArrayList<Body> bodies = new ArrayList<>();

    // Peer review: Ignore
    // TODO: Add spring between particles
    Vector2D spring(double k, double x0, Point2D A, Point2D B){
        double delta_x = x0 - A.distance(B);

        return A.dir(B).scale(k * delta_x);
    }

    /**
     * returns the coulomb force on particle A, by particle B
     */
    Vector2D coulomb(Particle A, Particle B){
        // B.dir(A) returns a normalized vector, pointing in the direction of the force, which is then scaled by the force between the particles.
        return B.dir(A).scale(K * A.getCharge() * B.getCharge() / A.distanceSq(B));
    }

    Vector2D gravity(Particle A, Particle B){
        return A.dir(B).scale(G * A.getMass() * B.getMass() / A.distanceSq(B));
    }

    /**
     * Run time step, the real world duration of every step is decided by DT
     */
    void runTimeStep() {
        ticksElapsed++; // debug

        // update position and velocity for each particle
        for(Particle p: particles){
            p.updatePosition(DT);
        }

        for (Particle pa : particles) {
            // Reset force before applying new forces.
            pa.resetForce();
            // for each other particle, add the forces between that particle and pa
            for(Particle pb: particles) {
                if(pa != pb) {
                    // Apply coulomb force
                    Vector2D cForce = coulomb(pa, pb);
                    pa.addForce(cForce);

                    //Vector2D gForce = gravity(pa, pb);
                    //pa.addForce((gForce));

                }
            }
        }

        /*
        for(Body b: bodies){
            b.resetTroque();
            // for each non central force
        }
        */

        // update position and velocity for each particle
        for(Particle p: particles){

            p.updateVelocity(DT);
        }

        // Notify all tick listeners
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

    // Ignore this
    public void addBody(Body b){
        particles.add(b);
        bodies.add(b);
    }


//    main.generics.Vector2D lorentz(main.Particle A, main.generics.Vector2D B){
//        return A.cross(B).scale(A.getCharge());
//    }
}
