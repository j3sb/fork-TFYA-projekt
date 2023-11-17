package main.window;

import main.generics.Vector2D;

/**
 * Defines where and how zoomed the Camera is whatching at the game
 * @author jonas
 * @since 1.0
 */
public class Camera
{
	private Vector2D pos;
	private double zoom;

	/**
	 * Creates a camera that defines what the user can see
	 */
	public Camera() {
		pos = new Vector2D(-900.0, -500.0);
		zoom = 1;
	}

	/**
	 * Gives the relative position between itself and an object
	 * @param object Position you want to get the relative position to
	 * @return Position relative to the given object to itself
	 */
	public Vector2D getRelativePos(Vector2D object, double screenRatio){
		double halfZoom = getZoom() / 2;
		double halfRatioZoom = halfZoom / screenRatio;

		Vector2D vector = new Vector2D(object.getX() - this.getPos().getX() + halfRatioZoom, object.getY() - this.getPos().getY() + halfZoom);
		return vector;
	}

	/**
	 * Returns the zoom of the camera
	 * @return Integer that defines how much the camera is zoomed
	 */
	public double getZoom() {
		return zoom;
	}

	/**
	 * Returns the position of the camera
	 * @return Position object of the camera
	 */
	public Vector2D getPos(){
		return pos;
	}

	/**
	 * Defines the position of the camera on the x and y axis
	 * @param pos Position object that defines the position of the camera
	 */
	public void setPos(final Vector2D pos){
		this.pos = pos;
	}

	/**
	 * Defines the zoom of the camera
	 * @param zoom integer that defines how much the camera should be zoomed
	 */
	public void setZoom(final double zoom) {
		this.zoom = zoom;
	}
}
