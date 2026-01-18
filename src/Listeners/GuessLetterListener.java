package Listeners;

import Object.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GuessLetterListener implements ActionListener {
    private JLabel hangmanLabel;
    private final String word;
    private final char[] masked;
    private final JLabel wordLabel;
    private ImageIcon[] hangmanImages;
    private int tries;
    private int score;
    private JTextArea errorLetters;
    private StringBuilder wrongLetters = new StringBuilder();



    public GuessLetterListener(JLabel hangmanLabel,String word, char[] masked, JLabel wordLabel, ImageIcon[] hangmanImages) {
        this.hangmanLabel = hangmanLabel;
        this.word = word;
        this.masked = masked;
        this.wordLabel = wordLabel;
        this.hangmanImages = hangmanImages;
        this.tries = 0;
        this.score = 0;
    }

    public void setErrorLetters(JTextArea errorLetters) {
        this.errorLetters = errorLetters;

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String response = JOptionPane.showInputDialog(
                null,
                "Guess a letter:",
                "Guess",
                JOptionPane.QUESTION_MESSAGE
        );

        if (response == null || response.length() != 1) {
            return;
        }

        char guess = response.toLowerCase().charAt(0);
        boolean found = false;

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == guess && masked[i] == '_') {
                masked[i] = guess;
                score += 10;
                found = true;
            }
        }
        wordLabel.setText(String.valueOf(masked));

        if (!found) {
            tries++;
            JOptionPane.showMessageDialog(null, "Wrong guess!");
            hangmanLabel.setIcon(hangmanImages[tries]);

            if (wrongLetters.indexOf(String.valueOf(guess)) == -1) {
                wrongLetters.append(guess).append(" ");
                errorLetters.setText(wrongLetters.toString());
                errorLetters.setCaretPosition(0);
            }
        }

        if (tries >= hangmanImages.length - 1) {
            JOptionPane.showMessageDialog(null, "Game over! The word was: " + word);
            System.exit(0);
        }

        if (!String.valueOf(masked).contains("_")) {
            JOptionPane.showMessageDialog(null, "🎉 You won!");
            String localName = JOptionPane.showInputDialog(
                    null,
                    "What is your name",
                    "Leaderboard",
                    JOptionPane.QUESTION_MESSAGE);

            String localDate = JOptionPane.showInputDialog(
                    null,
                    "Type date of game",
                    "Leaderboard",
                    JOptionPane.QUESTION_MESSAGE);
            UserScore user = new UserScore(localName, score, localDate);
            UserScore.addScore(user);
            System.exit(0);
        }
    }
}
