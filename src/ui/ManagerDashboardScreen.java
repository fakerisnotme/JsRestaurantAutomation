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
        clockInLabel.setForeground(new Color(34, 139, 34));

        topPanel.add(titleLabel);
        topPanel.add(idLabel);
        topPanel.add(clockInLabel);
        add(topPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 20, 20));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 100, 40, 100));

        JButton reportsButton = createMenuButton("View Reports", new Color(147, 112, 219));
        JButton employeesButton = createMenuButton("Manage Employees", new Color(244, 164, 96));
        JButton floorButton = createMenuButton("View Floor Status", new Color(245, 222, 179));
        JButton inventoryButton = createMenuButton("Inventory", new Color(144, 238, 144));
        JButton analyticsButton = createMenuButton("Sales Analytics", new Color(173, 216, 230));
        JButton logoutButton = createMenuButton("Logout", new Color(139, 0, 0));

        buttonPanel.add(reportsButton);
        buttonPanel.add(employeesButton);
        buttonPanel.add(floorButton);
        buttonPanel.add(inventoryButton);
        buttonPanel.add(analyticsButton);
        buttonPanel.add(logoutButton);

        add(buttonPanel, BorderLayout.CENTER);

        employeesButton.addActionListener(e -> {
            new EmployeeManagementScreen().setVisible(true);
        });

        floorButton.addActionListener(e -> {
            new ManagerFloorScreen().setVisible(true);
        });

        logoutButton.addActionListener(e -> {
            this.dispose();
            new LoginScreen().setVisible(true);
        });
    }

    private JButton createMenuButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);
        if (bgColor.equals(new Color(139, 0, 0))) {
            button.setForeground(Color.WHITE);
        }
        return button;
    }
}