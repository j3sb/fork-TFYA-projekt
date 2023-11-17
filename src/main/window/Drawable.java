package main.window;

import java.awt.*;

public interface Drawable {
    void draw(final Graphics g, Dimension screen_dim, Camera camera);
}
