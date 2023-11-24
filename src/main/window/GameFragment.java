package main.window;

import main.Body;
import main.Particle;
import main.Physics;
import main.TickListener;
import main.generics.Vector2D;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GameFragment extends JComponent implements TickListener, MouseListener, MouseWheelListener, MouseMotionListener {
    ArrayList<main.window.Drawable> drawables = new ArrayList<>();
    Physics physics = new Physics();
    private Camera camera;
    private Point oldMousePos = null;
    private final static double ZOOM_SPEED = 0.1;

    public GameFragment(){
        physics.addTickListener(this);
        physics.start();

        camera = new Camera();
        addMouseListener(this);
        addMouseWheelListener(this);
        addMouseMotionListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);


        Dimension size = this.getSize();
//        screenRatio = size.getHeight() / size.getWidth();

        // draw background
        g.setColor(new Color(222,222,222));
        g.fillRect(0,0, size.width, size.height);

        // draw mostly particles
        for(Drawable drawable: drawables) {
            drawable.draw(g, size, camera);
        }

        Toolkit.getDefaultToolkit().sync(); // fix framerate on linux (?): https://stackoverflow.com/questions/19480076/java-animation-stutters-when-not-moving-mouse-cursor
    }

    @Override public void notifyTick() {
        repaint();
    }

    public void addParticle(Particle p){
        addDrawable(p);
        physics.addParticle(p);
    }
    public void addBody(Body b){
        addDrawable(b);
        physics.addParticle(b);
    }

    public void addDrawable(main.window.Drawable d){
        drawables.add(d);
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {

    }

    @Override public void mousePressed(final MouseEvent e) {
        oldMousePos = e.getPoint(); // update point before dragging
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {

    }

    /**
     * used to move across the map with mouse draggning
     * @param e MouseEvent used to get the mouses position
     */
    @Override public void mouseDragged(final MouseEvent e) {
        Point currentPos = e.getPoint();
        Vector2D cameraPos = camera.getPos();
        if(oldMousePos == null){
            oldMousePos = currentPos;
        }
        camera.setPos(new Vector2D(cameraPos.getX() + (oldMousePos.getX() - currentPos.getX()), cameraPos.getY() + (oldMousePos.getY() - currentPos.getY())));
        oldMousePos = currentPos;
        repaint();
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {

    }

    @Override public void mouseWheelMoved(final MouseWheelEvent e) {
        camera.setZoom(camera.getZoom() + e.getWheelRotation() * ZOOM_SPEED);
        repaint();
    }
}
