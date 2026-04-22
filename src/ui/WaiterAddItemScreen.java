package ui;

import models.MenuItem;
import models.Order;
import models.OrderItem;
import models.User;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class WaiterAddItemScreen extends JFrame {
    private Order currentOrder;
    private WaiterOrderSummaryScreen parentScreen;
    private JComboBox<String> categoryBox, itemBox;
    private JSpinner qtySpinner;
    private JTextField seatField, notesField;
    private Map<String, MenuItem[]> menuDatabase;

    public WaiterAddItemScreen(Order order, User waiter, WaiterOrderSummaryScreen parent) {
        this.currentOrder = order;
        this.parentScreen = parent;

        setupMenuDatabase();

        setTitle("J's Corner Restaurant - Add Item");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(253, 235, 208));
        setLayout(new BorderLayout(10, 10));

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        JLabel nameLabel = new JLabel("Waiter " + waiter.getName(), SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        nameLabel.setForeground(new Color(139, 0, 0));
        header.add(nameLabel);
        header.add(new JLabel("Employee ID: " + waiter.getEmpID(), SwingConstants.CENTER));
        add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 15));
        formPanel.setOpaque(false);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 20, 40));

        formPanel.add(new JLabel("Category:"));
        categoryBox = new JComboBox<>(menuDatabase.keySet().toArray(new String[0]));
        formPanel.add(categoryBox);

        formPanel.add(new JLabel("Menu Item:"));
        itemBox = new JComboBox<>();
        updateItemBox((String) categoryBox.getSelectedItem());
        formPanel.add(itemBox);

        categoryBox.addActionListener(e -> updateItemBox((String) categoryBox.getSelectedItem()));

        formPanel.add(new JLabel("Quantity:"));
        qtySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        formPanel.add(qtySpinner);

        formPanel.add(new JLabel("Seat Number:"));
        seatField = new JTextField();
        formPanel.add(seatField);

        formPanel.add(new JLabel("Notes:"));
        notesField = new JTextField();
        formPanel.add(notesField);

        add(formPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        bottomPanel.setOpaque(false);

        JButton deleteBtn = new JButton("Cancel / Delete Item");
        deleteBtn.setBackground(new Color(139, 0, 0));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.addActionListener(e -> returnToSummary());

        JButton addBtn = new JButton("Add Item");
        addBtn.setBackground(new Color(34, 139, 34));
        addBtn.setForeground(Color.WHITE);
        addBtn.addActionListener(e -> saveItemToOrder());

        bottomPanel.add(deleteBtn);
        bottomPanel.add(addBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void setupMenuDatabase() {
        menuDatabase = new HashMap<>();
        menuDatabase.put("Burgers", new MenuItem[]{
                new MenuItem(1, "Bacon Cheeseburger", "Burgers", 12.99f),
                new MenuItem(2, "Classic Burger", "Burgers", 10.99f)
        });
        menuDatabase.put("Soups/Salads", new MenuItem[]{
                new MenuItem(3, "Caesar Salad", "Soups/Salads", 8.99f),
                new MenuItem(4, "Tomato Soup", "Soups/Salads", 6.50f)
        });
    }

    private void updateItemBox(String category) {
        itemBox.removeAllItems();
        for (MenuItem item : menuDatabase.get(category)) {
            itemBox.addItem(item.getName());
        }
    }

    private void saveItemToOrder() {
        if (seatField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a seat number.");
            return;
        }

        String category = (String) categoryBox.getSelectedItem();
        String selectedItemName = (String) itemBox.getSelectedItem();
        MenuItem selectedItem = null;

        for (MenuItem item : menuDatabase.get(category)) {
            if (item.getName().equals(selectedItemName)) {
                selectedItem = item;
                break;
            }
        }

        int seat = Integer.parseInt(seatField.getText().trim());
        int qty = (Integer) qtySpinner.getValue();
        String notes = notesField.getText().trim();

        OrderItem newOrderItem = new OrderItem(seat, notes, selectedItem, qty);
        currentOrder.addItem(newOrderItem);

        parentScreen.refreshTable();
        returnToSummary();
    }

    private void returnToSummary() {
        this.dispose();
        parentScreen.setVisible(true);
    }
}