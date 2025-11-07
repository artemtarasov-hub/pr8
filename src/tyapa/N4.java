package tyapa;

import javax.swing.JFrame;

public class N4 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Animation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.add(new AnimationPanel());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}