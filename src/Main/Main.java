package Main;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame window = new JFrame();

        window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        window.setResizable(true);
        window.setTitle("2D Adventure");

        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);
        gamePanel.setUpGame();

        gamePanel.startGameThread();

        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }
}
