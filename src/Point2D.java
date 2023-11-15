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

    Vector2D sub(Point2D o){
        return new Vector2D(getX() - o.getX(), getY() - o.getY());
    }
}
