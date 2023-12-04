package main;

import main.generics.Units;
import main.generics.Vector2D;
import main.window.Camera;

import java.awt.*;

// Ignore this file for the peer review

public class Body extends Particle {
    protected double angle;
    protected double angular_velocity;
    protected double torque;
    protected double moment_of_inertia;
    protected Vector2D center_of_gravity;

    public Body(double x, double y, double charge, double mass, Vector2D velocity, double size, Color color, double initial_angle, double initial_angle_velocity, double moment_of_inertia, Vector2D center_of_gravity) {
        super(x, y, charge, mass, velocity, size, color);
        this.angle = initial_angle;
        this.angular_velocity = initial_angle_velocity;
        this.torque = 0;
        this.moment_of_inertia = moment_of_inertia;
        this.center_of_gravity = center_of_gravity;
    }

    @Override
    public void draw(final Graphics g, Dimension screen_dim, Camera camera) {
        Vector2D relative_pos = camera.getRelativePos(new Vector2D(x * Units.scale, y * Units.scale), screen_dim.getHeight() / screen_dim.getWidth());
        g.setColor(color);

        Graphics2D gg = (Graphics2D) g.create();
        gg.rotate(angle, relative_pos.getX() / camera.getZoom() + center_of_gravity.getX(), relative_pos.getY() / camera.getZoom() + center_of_gravity.getY());
        gg.fillRect((int) (relative_pos.getX() / camera.getZoom()), (int) (relative_pos.getY() / camera.getZoom()), (int) (size / camera.getZoom()), (int) (size / camera.getZoom()));
        gg.dispose();
//        System.out.println("drawing body at " + relative_pos);
    }

    public void addTorque(final double t) {
        this.torque += t;
    }

    public void resetTroque() {
        this.torque = 0;
    }

    @Override
    void updatePosition(double DT) {
        super.updatePosition(DT);
        angle += angular_velocity;
        double angular_acceleration = torque / moment_of_inertia;
        addAngularVelocity(angular_acceleration);

    }


    void addAngularVelocity(double av) {
        angular_velocity += av;
    }
}
