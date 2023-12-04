package main.generics;

/**
 * Generic class that holds x and y coordinates
 * Peer review: This class needs to be refactored, so don't think about it too much.
 * @author jonas
 * @since 1.0
 */
public class Vector2D
{
    // creates a warning in the inspection but it is exactly the problem i am trying to fix
    private double x, y;

    /**
     * Creates a string that defines the object. Used for debugging
     *
     * @return String that defines the object
     */
    @Override public String toString() {
        return "main.generics.Vector2D{" + "x=" + x + ", y=" + y + '}';
    }

    /**
     * Creates an object with 2 dimensions
     * @param x Whole number on the x axis
     * @param y Whole number on the y axis
     */
    public Vector2D(final double x, final double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Redefines the vector on both axis
     * @param vector2D A vector that will replace this one
     */
    public void setVector(Vector2D vector2D){
        this.x = vector2D.getX();
        this.y = vector2D.getY();
    }

    /**
     * Value on the x axis
     * @return The value of the x axis
     */
    public double getX() {
        return x;
    }

    /**
     * Value on the y axis
     * @return The value of the y axis
     */
    public double getY() {
        return y;
    }

    /**
     * mutliply both axis
     * @param factor what to multiply the axis wiht
     */
    public Vector2D scale(final double factor){
        x *= factor;
        y *= factor;

        return this;
    }

    /**
     * return and normalize this vector
     * */
    public Vector2D normalize() {
        return scale(1/magnitude());
    }

    /**
     * return the magnitude of this vector
     * */
    public double magnitude() {
        return Math.sqrt(x*x + y*y);
    }


    /**
     * add another vector to this and return it
     */
    public Vector2D add(Vector2D o){
        x += o.x;
        y += o.y;
        return this;
    }
}
