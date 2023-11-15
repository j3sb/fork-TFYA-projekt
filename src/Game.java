import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Game extends JFrame {
    JPanel panel;

    public Game() {
        setTitle("Whack A Mole");
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 608, 720);

        JPanel contentPane = new JPanel();

        contentPane.setBackground(new Color(229, 0, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);

        setContentPane(contentPane);

        panel = new JPanel(); //initialise the object
        panel.setBackground(new Color(28, 113, 255));
        panel.setBounds(32, 105, 535, 546);
        panel.setLayout(null);

        contentPane.add(panel);
    }
}
