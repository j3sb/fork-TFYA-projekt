import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GameFragment extends JComponent implements TickListener {
    ArrayList<Drawable> drawables = new ArrayList<>();
    Physics physics = new Physics();

    GameFragment(){
        physics.addTickListener(this);
        physics.start();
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
            drawable.draw(g, size);
        }
    }

    @Override public void notifyTick() {
        repaint();
    }

    public void addParticle(Particle p){
        addDrawable(p);
        physics.addParticle(p);
    }

    public void addDrawable(Drawable d){
        drawables.add(d);
    }
}
