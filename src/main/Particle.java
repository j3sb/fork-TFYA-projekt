package main;

import main.generics.Point2D;
import main.generics.Units;
import main.generics.Vector2D;
import main.window.Camera;
import main.window.Drawable;

import java.awt.*;

public class Particle extends Point2D implements Drawable {
    protected double charge;
    protected Vector2D force;
    protected double mass;
    protected Vector2D velocity;
    protected int size;
    protected Color color;

    public Particle(double x, double y, double charge, double mass, Vector2D velocity, double size, Color color){
        super(x, y);
        this.charge = charge;
        this.velocity = velocity;
        this.mass = mass;
        this.size = (int) size;
        this.color = color;
        this.force = new Vector2D(0, 0);
    }

    @Override
    public void draw(final Graphics g, Dimension screen_dim, Camera camera){
        Vector2D relative_pos = camera.getRelativePos(new Vector2D(x * Units.scale, y * Units.scale), screen_dim.getHeight() / screen_dim.getWidth());
        g.setColor(color);
        g.fillOval((int) (relative_pos.getX() / camera.getZoom()), (int)(relative_pos.getY() / camera.getZoom()), (int)(size / camera.getZoom()), (int)(size / camera.getZoom()));
    }

    /**
     * update velocity and position according to the leapfrog algorithm
     * */
    void updatePosition(double DT){
        x += velocity.getX() * DT;
        y += velocity.getY() * DT;


//        System.out.println("pos " + x + "," + y);
//        System.out.println("vel " + velocity.getX() + "," + velocity.getY() + " mag " + velocity.magnitude());
    }

    void updateVelocity(double DT){
        Vector2D acceleration = force.scale(1 / mass);
        addVelocity(acceleration.scale(DT));
    }

    double getCharge(){
        return charge;
    }

    double getMass(){
        return mass;
    }

    Vector2D getVelocity(){return velocity;}

    double getSize(){
        return size;
    }

    Vector2D getForce() {
        return force;
    }

    void setVelocity(Vector2D v) {
        velocity = v;
    }

    void addVelocity(Vector2D v) {
        velocity.add(v);
    }

    void resetForce(){
        force.scale(0);
    }

    void addForce(final Vector2D f){
        force.add(f);
    }

}
