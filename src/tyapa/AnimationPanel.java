package tyapa;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AnimationPanel extends JPanel implements ActionListener {
    private BouncingShape shape;
    private Timer timer;

    public AnimationPanel() {
        shape = new BouncingShape(50, 50, 40, 40, Color.BLUE, 5, 5);
        timer = new Timer(16, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        shape.draw(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        shape.move(getWidth(), getHeight());
        repaint();
    }
}