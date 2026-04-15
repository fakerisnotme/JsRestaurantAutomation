package ui;

import models.Table;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class ManagerFloorScreen extends JFrame {
    private Map<String, Table> restaurantTables;

    public ManagerFloorScreen() {
        setTitle("J's Corner Restaurant - Manager Floor Status");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(253, 235, 208));
        setLayout(new BorderLayout(10, 10));

        initializeTables();

        JLabel titleLabel = new JLabel("Manager Floor Status", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(new Color(139, 0, 0));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel(new GridLayout(6, 6, 15, 15));
        gridPanel.setOpaque(false);
        gridPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        String[] columns = {"A", "B", "C", "D", "E", "F"};
        for (int row = 1; row <= 6; row++) {
            for (String col : columns) {
                String tableID = col + row;

                if (row <= 4 && (col.equals("C") || col.equals("D"))) {
                    gridPanel.add(new JLabel("")); // Add empty space
                } else {
                    JButton tableButton = createTableButton(tableID);
                    gridPanel.add(tableButton);
                }
            }
        }

        add(gridPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);
        JButton backButton = new JButton("Back to Dashboard");
        backButton.setBackground(new Color(139, 0, 0));
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(e -> this.dispose());
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void initializeTables() {
        restaurantTables = new HashMap<>();
        // Default capacity is 4 seats per table according to Sprint instructions
        String[] columns = {"A", "B", "C", "D", "E", "F"};
        for (int row = 1; row <= 6; row++) {
            for (String col : columns) {
                String id = col + row;
                restaurantTables.put(id, new Table(id, 4));
            }
        }
    }

    private JButton createTableButton(String tableID) {
        JButton button = new JButton(tableID);
        button.setBackground(new Color(34, 139, 34)); // Default Green (Ready)
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);

        button.addActionListener(e -> openTableEditor(tableID));

        return button;
    }

    private void openTableEditor(String tableID) {
        Table selectedTable = restaurantTables.get(tableID);

        String[] options = {"Add Seats", "Join with Another Table", "Cancel"};
        int choice = JOptionPane.showOptionDialog(this,
                "Table " + tableID + " has " + selectedTable.getCapacity() + " seats.\nWhat would you like to modify?",
                "Edit Table Layout",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]);

        if (choice == 0) { // Add Seats
            String extra = JOptionPane.showInputDialog(this, "How many seats are you adding?");
            if (extra != null && !extra.trim().isEmpty()) {
                try {
                    selectedTable.addSeats(Integer.parseInt(extra.trim()));
                    JOptionPane.showMessageDialog(this, "Table " + tableID + " now has " + selectedTable.getCapacity() + " seats.");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid number.");
                }
            }
        } else if (choice == 1) { // Join Tables
            String otherTable = JOptionPane.showInputDialog(this, "Enter the ID of the table to join with (e.g., B1):");
            if (otherTable != null && restaurantTables.containsKey(otherTable.toUpperCase())) {
                selectedTable.joinWithTable(otherTable.toUpperCase());
                JOptionPane.showMessageDialog(this, "Table " + tableID + " is now joined with Table " + otherTable.toUpperCase());
            } else if (otherTable != null) {
                JOptionPane.showMessageDialog(this, "Table ID not found.");
            }
        }
    }
}