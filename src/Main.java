import Listeners.ExitButtonListener;
import Listeners.PlayButtonListener;
import Listeners.ScoreButtonListener;

import javax.swing.*;

public class Main {

    public static void main(String[] args){

        JFrame frame = new JFrame("Hangman Game");
        frame.setResizable(true);
        frame.setBounds(0,0,1024,600);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);

        JButton playButton = new JButton("Play");
        playButton.setBounds(450,200,150,70);
        playButton.addActionListener(new PlayButtonListener(frame));

        JButton exitButton = new JButton("Exit");
        exitButton.setBounds(0,520,120,40);
        exitButton.addActionListener(new ExitButtonListener());

        JButton scoreButton = new JButton("Score");
        scoreButton.setBounds(450,340,150,70);
        scoreButton.addActionListener(new ScoreButtonListener());

        mainPanel.add(scoreButton);
        mainPanel.add(exitButton);
        mainPanel.add(playButton);

        frame.setContentPane(mainPanel);
        frame.setVisible(true);
    }
}
