package tyapa;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MatchScorer extends JFrame {
    private int milanScore = 0;
    private int madridScore = 0;

    private JButton milanButton;
    private JButton madridButton;
    private JLabel resultLabel;
    private JLabel lastScorerLabel;
    private JLabel winnerLabel;

    public MatchScorer() {
        super("Матч AS Milan версус Реал Мадрид");
        milanButton = new JButton("ФК Милан");
        madridButton = new JButton("Реал Мадрид");
        resultLabel = new JLabel("Результат: 0 X 0", SwingConstants.CENTER);
        lastScorerLabel = new JLabel("Последний забвиший гол: N/A", SwingConstants.CENTER);
        winnerLabel = new JLabel("Победитель: DRAW", SwingConstants.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(milanButton);
        buttonPanel.add(madridButton);

        JPanel labelPanel = new JPanel(new GridLayout(3, 1));
        labelPanel.add(resultLabel);
        labelPanel.add(lastScorerLabel);
        labelPanel.add(winnerLabel);

        add(labelPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        milanButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                milanScore++;
                lastScorerLabel.setText("Последний забил: AC Milan");
                updateWinner();
            }
        });

        madridButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                madridScore++;
                lastScorerLabel.setText("Последний забил: Реал Мадрид");
                updateWinner();
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void updateWinner() {
        resultLabel.setText("Результат: " + milanScore + " X " + madridScore);
        if (milanScore > madridScore) {
            winnerLabel.setText("Победитель: Милан");
        } else if (madridScore > milanScore) {
            winnerLabel.setText("Победитель: Реал Мадрид");
        } else {
            winnerLabel.setText("Победитель: Ничья");
        }
    }

    public static void main(String[] args) {
        new MatchScorer();
    }
}