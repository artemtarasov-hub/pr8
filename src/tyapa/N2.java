package tyapa;

import javax.swing.JFrame; // Импортируем JFrame

public class N2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("20 Рандомов");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.add(new DrawingPanel());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
