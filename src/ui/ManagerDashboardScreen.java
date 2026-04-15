package ui;

import models.User;

import javax.swing.*;
import java.awt.*;

public class ManagerDashboardScreen extends JFrame {
    private User loggedInManager;

    public ManagerDashboardScreen(User manager) {
        this.loggedInManager = manager;

        setTitle("J's Corner Restaurant - Manager Dashboard");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(253, 235, 208));
        setLayout(new BorderLayout(10, 10));

        // Top Panel: Welcome Message
        JPanel topPanel = new JPanel(new GridLayout(3, 1));
        topPanel.setOpaque(false);
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JLabel titleLabel = new JLabel("Welcome, " + manager.getName(), SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(139, 0, 0));

        JLabel idLabel = new JLabel("Employee ID: " + manager.getEmpID(), SwingConstants.CENTER);
        idLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel clockInLabel = new JLabel("✔ You are currently clocked in", SwingConstants.CENTER);
        clockInLabel.setFont(new Font("Arial", Font.BOLD, 14));
        clockInLabel.setForeground(new Color(34, 139, 34)); // Green

        topPanel.add(titleLabel);
        topPanel.add(idLabel);
        topPanel.add(clockInLabel);
        add(topPanel, BorderLayout.NORTH);

        // Center Panel: The Dashboard Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 20, 20));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 100, 40, 100));

        JButton reportsButton = createMenuButton("View Reports", new Color(147, 112, 219)); // Purple
        JButton employeesButton = createMenuButton("Manage Employees", new Color(244, 164, 96)); // Orange
        JButton floorButton = createMenuButton("View Floor Status", new Color(245, 222, 179)); // Wheat
        JButton inventoryButton = createMenuButton("Inventory", new Color(144, 238, 144)); // Light Green
        JButton analyticsButton = createMenuButton("Sales Analytics", new Color(173, 216, 230)); // Light Blue
        JButton logoutButton = createMenuButton("Logout", new Color(139, 0, 0)); // Dark Red

        buttonPanel.add(reportsButton);
        buttonPanel.add(employeesButton);
        buttonPanel.add(floorButton);
        buttonPanel.add(inventoryButton);
        buttonPanel.add(analyticsButton);
        buttonPanel.add(logoutButton);

        add(buttonPanel, BorderLayout.CENTER);

        // --- Button Actions ---

        // 1. Manage Employees
        employeesButton.addActionListener(e -> {
            new EmployeeManagementScreen().setVisible(true);
        });

        // 2. View Floor Status
        floorButton.addActionListener(e -> {
            new ManagerFloorScreen().setVisible(true);
        });

        // 3. Logout
        logoutButton.addActionListener(e -> {
            this.dispose();
            new LoginScreen().setVisible(true);
        });

        // The others are placeholders for future sprints!
        reportsButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Reports coming in Sprint 3!"));
        inventoryButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Inventory coming in Sprint 3!"));
        analyticsButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Analytics coming in Sprint 3!"));
    }

    // Helper method to style the buttons nicely
    private JButton createMenuButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);
        if (bgColor.equals(new Color(139, 0, 0))) {
            button.setForeground(Color.WHITE); // Make text white on the dark red button
        }
        return button;
    }
}