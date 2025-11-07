package tyapa;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.util.Random;

public class DrawingPanel extends JPanel {

    private Shape[] shapes = new Shape[20];

    public DrawingPanel() {
        Random rand = new Random();

        for (int i = 0; i < 20; i++) {
            int x = rand.nextInt(600);
            int y = rand.nextInt(600);

            Color color = new Color(rand.nextInt(256),
                    rand.nextInt(256),
                    rand.nextInt(256));

            if (rand.nextBoolean()) {
                shapes[i] = new Circle(color, x, y, rand.nextInt(50));
            } else {
                shapes[i] = new Rect(color, x, y, rand.nextInt(100), rand.nextInt(100));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Shape shape : shapes) {
            shape.draw(g);
        }
    }
}