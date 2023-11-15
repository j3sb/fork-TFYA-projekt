import java.awt.*;

public class Particle extends Point2D implements Drawable {
    private double charge;
    private Vector2D force;
    private double mass;
    private Vector2D velocity;
    private int size;
    private Color color;

    Particle(double x, double y, double charge, double mass, Vector2D velocity, double size, Color color){
        super(x, y);
        this.charge = charge;
        this.velocity = velocity;
        this.mass = mass;
        this.size = (int) size;
        this.color = color;
        this.force = new Vector2D(0, 0);
    }

    @Override
    public void draw(final Graphics g, Dimension screen_dim){
        g.setColor(color);
        g.fillOval((int)(x * Units.scale + screen_dim.width / 2), (int)(y * Units.scale + screen_dim.height / 2), size, size);
    }

    void updatePosition(double DT){
        x += velocity.getX() * DT;
        y += velocity.getY() * DT;
        Vector2D acceleration = force.scale(1 / mass);
        addVelocity(acceleration.scale(DT));

//        System.out.println("pos " + x + "," + y);
//        System.out.println("vel " + velocity.getX() + "," + velocity.getY() + " mag " + velocity.magnitude());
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
