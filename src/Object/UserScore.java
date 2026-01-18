package Object;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.Random;


public class UserScore {
    private String username;
    private int score;
    private String date;

    public String getUsername() {
        return username;
    }

    public int getScore() {
        return score;
    }

    public String getDate() {
        return date;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public UserScore(){}
    public UserScore(String username, int score, String date){
        this.username = username;
        this.score = score;
        this.date = date;
    }
    public static ArrayList<String> readFileBuffer(String file){
        ArrayList<String> result = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String line;
            while((line = br.readLine()) != null){
                result.add(line);
            }
        }
        catch (Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return result;
    }

    public static String getRandomElement(ArrayList<String> result){
        Random rand = new Random();
        return result.get(rand.nextInt(result.size()));
    }

    public static char[] createMaskedWord(String word) {
        char[] masked = new char[word.length()];

        for (int i = 0; i < word.length(); i++) {
            if (i == 0 || i == 2) {
                masked[i] = word.charAt(i);
            } else {
                masked[i] = '_';
            }
        }
        return masked;
    }
    public static void addScore(UserScore userScore){
        try{
            String url = ""; //jdbc connection path
            Connection conn = DriverManager.getConnection(url);
            try (conn){
                conn.setAutoCommit(false);
                try (PreparedStatement s = conn.prepareStatement("INSERT INTO UserScore (username, score, date)" +
                 "VALUES (?, ?, ?);"))
                {
                     s.setString(1, userScore.getUsername());
                     s.setInt(2, userScore.getScore());
                     s.setString(3, userScore.getDate());
                     s.executeUpdate();
                     conn.commit();
                }
            }
            catch (Exception e){
                conn.rollback();
                throw e;
            }
        }
        catch (Exception x){
            JOptionPane.showMessageDialog(null,x.getMessage());
        }
        finally{
            JOptionPane.showMessageDialog(null, "Connection closed");
        }
    }


}
