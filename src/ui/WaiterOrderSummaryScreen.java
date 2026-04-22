package ui;

import models.Order;
import models.OrderItem;
import models.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class WaiterOrderSummaryScreen extends JFrame {
    private Order currentOrder;
    private User loggedInWaiter;
    private JFrame parentScreen;
    private DefaultTableModel tableModel;

    public WaiterOrderSummaryScreen(Order order, User waiter, JFrame parent) {
        this.currentOrder = order;
        this.loggedInWaiter = waiter;
        this.parentScreen = parent;

        setTitle("J's Corner Restaurant - Order Summary");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(253, 235, 208));
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JPanel headerInfo = new JPanel(new GridLayout(2, 1));
        headerInfo.setOpaque(false);
        JLabel waiterName = new JLabel("Waiter " + waiter.getName(), SwingConstants.CENTER);
        waiterName.setFont(new Font("Arial", Font.BOLD, 18));
        waiterName.setForeground(new Color(139, 0, 0));
        JLabel empId = new JLabel("Employee ID: " + waiter.getEmpID(), SwingConstants.CENTER);
        headerInfo.add(waiterName);
        headerInfo.add(empId);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBackground(new Color(139, 0, 0));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFocusPainted(false);
        logoutBtn.addActionListener(e -> {
            this.dispose();
            parentScreen.dispose();
            new LoginScreen().setVisible(true);
        });

        topPanel.add(headerInfo, BorderLayout.CENTER);
        topPanel.add(logoutBtn, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setOpaque(false);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        JPanel orderDetails = new JPanel(new GridLayout(2, 3, 5, 5));
        orderDetails.setOpaque(false);

        JLabel tableLabel = new JLabel("Table " + order.getTableID());
        tableLabel.setFont(new Font("Arial", Font.BOLD, 16));

        orderDetails.add(tableLabel);
        orderDetails.add(new JLabel("Server ID: " + waiter.getEmpID(), SwingConstants.CENTER));
        orderDetails.add(new JLabel("Order ID: #" + order.getOrderID(), SwingConstants.RIGHT));
        orderDetails.add(new JLabel("Status: " + order.getStatus()));
        orderDetails.add(new JLabel(""));
        orderDetails.add(new JLabel("Seats: 4", SwingConstants.RIGHT));

        centerPanel.add(orderDetails, BorderLayout.NORTH);

        String[] columns = {"Seat", "Item", "Qty", "Notes"};
        tableModel = new DefaultTableModel(columns, 0);
        JTable orderTable = new JTable(tableModel);
        orderTable.setRowHeight(30);
        orderTable.getTableHeader().setBackground(new Color(139, 0, 0));
        orderTable.getTableHeader().setForeground(Color.WHITE);
        orderTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(orderTable);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 50, 20, 50));

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        actionPanel.setOpaque(false);

        JButton addItemBtn = new JButton("Add Item");
        addItemBtn.setBackground(new Color(139, 0, 0));
        addItemBtn.setForeground(Color.WHITE);
        addItemBtn.setFocusPainted(false);
        addItemBtn.addActionListener(e -> {
            new WaiterAddItemScreen(currentOrder, loggedInWaiter, this).setVisible(true);
            this.setVisible(false);
        });

        JButton completeOrderBtn = new JButton("Complete order");
        completeOrderBtn.setBackground(new Color(34, 139, 34));
        completeOrderBtn.setForeground(Color.WHITE);
        completeOrderBtn.setFocusPainted(false);
        completeOrderBtn.addActionListener(e -> {
            System.out.println("\n=== KITCHEN QUEUE: NEW ORDER ===");
            System.out.println("Time: " + order.getTimePlaced());
            System.out.println("Order ID: #" + order.getOrderID() + " | Table: " + order.getTableID());
            System.out.println("Server ID: " + waiter.getEmpID());
            System.out.println("--------------------------------");
            for(OrderItem item : order.getItems()) {
                System.out.println("Seat " + item.getSeatNumber() + ": " +
                        item.getQuantity() + "x " + item.getMenuItem().getName() +
                        " (Notes: " + item.getModification() + ")");
            }
            System.out.println("================================\n");

            JOptionPane.showMessageDialog(this, "Order submitted to Kitchen Queue (See Console)");
            this.dispose();
            parentScreen.setVisible(true);
        });

        String[] statuses = {"Ready", "Occupied", "Dirty"};
        JComboBox<String> statusDropdown = new JComboBox<>(statuses);
        statusDropdown.setSelectedItem(order.getStatus());

        actionPanel.add(addItemBtn);
        actionPanel.add(completeOrderBtn);
        actionPanel.add(statusDropdown);

        JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        backPanel.setOpaque(false);

        JButton backBtn = new JButton("Back");
        backBtn.setBackground(new Color(139, 0, 0));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.addActionListener(e -> {
            this.dispose();
            parentScreen.setVisible(true);
        });

        backPanel.add(backBtn);

        bottomPanel.add(actionPanel);
        bottomPanel.add(backPanel);

        add(bottomPanel, BorderLayout.SOUTH);

        refreshTable();
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        for (OrderItem item : currentOrder.getItems()) {
            tableModel.addRow(new Object[]{
                    item.getSeatNumber(),
                    item.getMenuItem().getName(),
                    item.getQuantity(),
                    item.getModification()
            });
        }
    }
}