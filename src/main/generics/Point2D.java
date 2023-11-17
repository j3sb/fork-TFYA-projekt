package main.generics;

public class Point2D extends java.awt.geom.Point2D.Double {

    public Point2D(double x, double y) {
        super(x, y);
    }

    public int getIntX(){
        return (int) x;
    }

    public int getIntY(){
        return (int) y;
    }

    // return the vector from self to o
    public Vector2D dir(Point2D o){
        return new Vector2D(o.getX() - getX(), o.getY() - getY()).normalize();
    }
}
