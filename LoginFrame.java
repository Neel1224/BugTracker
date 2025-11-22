// src/ui/LoginFrame.java
package ui;

import dao.UserDAO;
import model.User;

import javax.swing.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {
    public LoginFrame() {
        setTitle("Bug Tracker - Login");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextField emailField = new JTextField(15);
        JPasswordField passwordField = new JPasswordField(15);
        JButton loginBtn = new JButton("Login");

        JPanel panel = new JPanel();
        panel.add(new JLabel("Email:")); panel.add(emailField);
        panel.add(new JLabel("Password:")); panel.add(passwordField); panel.add(loginBtn);
        add(panel);

        loginBtn.addActionListener(e -> {
            try {
                UserDAO userDAO = new UserDAO();
                User user = userDAO.login(emailField.getText(), new String(passwordField.getPassword()));
                if (user != null) {
                    JOptionPane.showMessageDialog(this, "Login successful!");
                    // Open next frame: bug list, main menu, etc.
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid credentials.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }

    // === ADD THIS MAIN METHOD ===
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}
