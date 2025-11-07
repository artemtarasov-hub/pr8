package tyapa;

import java.awt.Color;
import java.awt.Graphics;

public class BouncingShape {
    private int x, y, width, height;
    private Color color;
    private int dx, dy;

    public BouncingShape(int x, int y, int w, int h, Color c, int dx, int dy) {
        this.x = x;
        this.y = y;
        this.width = w;
        this.height = h;
        this.color = c;
        this.dx = dx;
        this.dy = dy;
    }

    public void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, width, height);
    }

    public void move(int panelWidth, int panelHeight) {
        x += dx;
        y += dy;

        if (x < 0 || x + width > panelWidth) {
            dx = -dx;
        }

        if (y < 0 || y + height > panelHeight) {
            dy = -dy;
        }
    }
}