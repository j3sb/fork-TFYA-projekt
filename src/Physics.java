import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class Physics {

    final double K = 1 / (4 * Math.PI *  8.8541878128e-12);
    final double G = 6.674e-11 * Units.m * Units.m * Units.m / Units.kg / Units.s / Units.s;

    int ticksElapsed = 0;

    private final static int ONE_SECOND = 1000;
    private final static int FPS = 60;
    private final static int FRAME_TIME = ONE_SECOND / FPS; // milliseconds

    private final static double DT = 0.002; // seconds

    private ArrayList<TickListener> tickListeners = new ArrayList<>();

    private ArrayList<Particle> particles = new ArrayList<>();

    Vector2D spring(double k, double x0, Point2D A, Point2D B){
        double delta_x = x0 - A.distance(B);

        return A.dir(B).scale(k * delta_x);
    }

    Vector2D coloumb(double k, Particle A, Particle B){
        return A.sub(B).scale(k * A.getCharge() * B.getCharge() / A.distance(B));
    }

    Vector2D gravity(Particle A, Particle B){
        return A.dir(B).scale(G * A.getMass() * B.getMass() / A.distanceSq(B));
    }

    void runTimeStep() {
        for (Particle pa : particles) {
            pa.resetForce();
            for(Particle pb: particles) {
                if(pa != pb) {
                    Vector2D cForce = coulomb(pa, pb).scale(DT);
                    pa.addForce(cForce);
                }
            }
        }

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


//    Vector2D lorentz(Particle A, Vector2D B){
//        return A.cross(B).scale(A.getCharge());
//    }
}
