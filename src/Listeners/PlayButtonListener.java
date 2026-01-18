package Listeners;
import Object.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PlayButtonListener implements ActionListener {


    private final  JFrame frame;//stores the frame

    public PlayButtonListener(JFrame frame) {
        this.frame = frame;
    }

    @Override
    public void actionPerformed(ActionEvent e){
        String s = ""; //path to words file

        JPanel gamePanel = new JPanel();
        gamePanel.setLayout(null);


        String randomWord = UserScore.getRandomElement(UserScore.readFileBuffer(s));
        char[] word = UserScore.createMaskedWord(randomWord);

        JLabel wordLabel = new JLabel();
        wordLabel.setFont(new Font("Monospaced", Font.BOLD, 40));
        wordLabel.setText(String.valueOf(word));
        wordLabel.setBounds(450,300,200,120);


        JLabel hangmanLabel = new JLabel();
        hangmanLabel.setBounds(430, -200, 700, 700);
        ImageIcon[] hangmanImages = new ImageIcon[7];
        for (int i = 0; i <= 6; i++) {
            ImageIcon icon = new ImageIcon("hang" + i + ".png"); // path to images (named hang1 etc to change between them as more mistake occur)
            Image scaled = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
            hangmanImages[i] = new ImageIcon(scaled);
        }


        JButton guessButton = new JButton("Guess");
        guessButton.setLayout(null);
        guessButton.setBounds(470,420,120,60);


        GuessLetterListener listener = new GuessLetterListener(hangmanLabel,randomWord,word,wordLabel,hangmanImages);
        JTextArea errorText = new JTextArea();
        errorText.setEditable(false);
        errorText.setLineWrap(true);
        errorText.setWrapStyleWord(true);
        errorText.setBounds(100,390,200,100);
        errorText.setBorder(BorderFactory.createTitledBorder("Wrong letters"));
        listener.setErrorLetters(errorText);
        guessButton.addActionListener(listener);


        JButton exitButton = new JButton("Exit");
        exitButton.setBounds(0,520,120,40);
        exitButton.addActionListener(new ExitButtonListener());

        gamePanel.add(errorText);
        gamePanel.add(hangmanLabel);
        gamePanel.add(exitButton);
        gamePanel.add(guessButton);
        gamePanel.add(wordLabel);

        frame.setContentPane(gamePanel);
        frame.revalidate();
        frame.repaint();
    }

}

