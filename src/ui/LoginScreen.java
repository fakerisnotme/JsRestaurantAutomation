package ui;

import models.User;
import utils.FileHandler;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class LoginScreen extends JFrame {
    private JTextField idField;
    private JPasswordField passwordField;

    public LoginScreen() {
        setTitle("J's Corner Restaurant - Login");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(253, 235, 208));

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel idLabel = new JLabel("User ID:");
        idLabel.setFont(new Font("Arial", Font.BOLD, 14));
        idField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 14));
        passwordField = new JPasswordField();

        JButton loginButton = new JButton("Login");
        loginButton.setBackground(new Color(139, 0, 0));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));

        panel.add(idLabel);
        panel.add(idField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(new JLabel("")); // Spacer
        panel.add(loginButton);

        add(panel, BorderLayout.CENTER);

        JLabel titleLabel = new JLabel("J's Corner Restaurant", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 24));
        titleLabel.setForeground(new Color(139, 0, 0));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        add(titleLabel, BorderLayout.NORTH);

        loginButton.addActionListener(e -> attemptLogin());
    }

    private void attemptLogin() {
        String enteredId = idField.getText().trim();
        String enteredPassword = new String(passwordField.getPassword());

        List<User> users = FileHandler.loadEmployees();
        User loggedInUser = null;

        for (User user : users) {
            if (user.getEmpID().equals(enteredId) && user.getPassword().equals(enteredPassword)) {
                loggedInUser = user;
                break;
            }
        }

        if (loggedInUser != null) {
            this.dispose(); // Close login screen

            if (loggedInUser.getRole().equals("Manager")) {
                new ManagerDashboardScreen(loggedInUser).setVisible(true);
            } else {
                // Placeholder until we build the other screens
                JOptionPane.showMessageDialog(this, "Welcome " + loggedInUser.getName() + "!\nDashboard coming soon.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Invalid ID or Password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}