import java.awt.*;

public class Particle extends Point2D {
    private double charge;
    private double weight;
    private int size;
    private Color color;

    Particle(double x, double y, double charge, double weight, int size, Color color){
        super(x, y);
        this.charge = charge;
        this.weight = weight;
        this.size = size;
        this.color = color;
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
