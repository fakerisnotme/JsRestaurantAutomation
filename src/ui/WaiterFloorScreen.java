package ui;

import models.Table;
import models.User;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class WaiterFloorScreen extends JFrame {
    private User loggedInWaiter;
    private Map<String, Table> restaurantTables;

    public WaiterFloorScreen(User waiter) {
        this.loggedInWaiter = waiter;
        this.restaurantTables = new HashMap<>();

        setTitle("J's Corner Restaurant - Waiter Floor: " + waiter.getName());
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(253, 235, 208));
        setLayout(new BorderLayout());

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        JLabel nameLabel = new JLabel("Waiter: " + waiter.getName(), SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 22));
        nameLabel.setForeground(new Color(139, 0, 0));

        header.add(nameLabel);
        add(header, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel(new GridLayout(6, 6, 10, 10));
        gridPanel.setOpaque(false);
        gridPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        String[] columns = {"A", "B", "C", "D", "E", "F"};
        for (int row = 1; row <= 6; row++) {
            for (String col : columns) {
                String id = col + row;

                Table t = new Table(id, 4);
                if (id.equals("A1")) t.setStatus("Occupied");
                if (id.equals("B2")) t.setStatus("Dirty");
                restaurantTables.put(id, t);

                if (row <= 4 && (col.equals("C") || col.equals("D"))) {
                    gridPanel.add(new JLabel(""));
                } else {
                    JButton tableBtn = new JButton(id);
                    tableBtn.setFont(new Font("Arial", Font.BOLD, 14));
                    tableBtn.setFocusPainted(false);

                    String status = t.getStatus();
                    if (status.equals("Ready")) {
                        tableBtn.setBackground(Color.GREEN);
                    } else if (status.equals("Occupied")) {
                        tableBtn.setBackground(Color.YELLOW);
                    } else if (status.equals("Dirty")) {
                        tableBtn.setBackground(Color.RED);
                    }

                    tableBtn.addActionListener(e -> {
                        new WaiterMenuScreen(id, this).setVisible(true);
                        this.setVisible(false);
                    });

                    gridPanel.add(tableBtn);
                }
            }
        }
        add(gridPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBackground(new Color(139, 0, 0));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.addActionListener(e -> {
            this.dispose();
            new LoginScreen().setVisible(true);
        });

        bottomPanel.add(logoutBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}