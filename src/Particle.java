import java.awt.*;

public class Particle extends Point2D implements Drawable {
    private double charge;
    private Vector2D force;
    private double mass;
    private Vector2D velocity;
    private int size;
    private Color color;

    Particle(double x, double y, double charge, double weight, int size, Color color){
        super(x, y);
        this.charge = charge;
        this.weight = weight;
        this.size = size;
        this.color = color;
        this.force = new Vector2D(0, 0);
    }

    void draw(final Graphics g){
        g.setColor(color);
        g.fillOval(getIntX(), getIntY(), size, size);
    }

    double getCharge(){
        return charge;
    }

    double getWeight(){
        return weight;
    }

    double getSize(){
        return size;
    }
}
