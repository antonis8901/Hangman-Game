package Listeners;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ScoreButtonListener implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e){
        StringBuilder sb = new StringBuilder();
        String url = ""; // Database Connection
        try (Connection c = DriverManager.getConnection(url)){
            try (Statement s = c.createStatement()){
                try (ResultSet r = s.executeQuery("SELECT * FROM UserScore"))
                {
                    while(r.next())
                        sb.append(String.format("ID: %d | %s | %d | %s%n",
                                r.getInt("id"),
                                r.getString("username"),
                                r.getInt("score"),
                                r.getString("date")
                        ));
                }
            }
        }
        catch (Exception x){
            JOptionPane.showMessageDialog(null, x);
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }
}
