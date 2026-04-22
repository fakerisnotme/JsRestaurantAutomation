package ui;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class WaiterMenuScreen extends JFrame {
    private String tableID;
    private WaiterFloorScreen floorScreen;
    private JPanel itemPanel;
    private Map<String, String[]> menuData;

    public WaiterMenuScreen(String tableID, WaiterFloorScreen floorScreen) {
        this.tableID = tableID;
        this.floorScreen = floorScreen;
        this.menuData = new HashMap<>();

        menuData.put("Soups/Salads", new String[]{"Caesar Salad", "House Salad", "Tomato Soup"});
        menuData.put("Entrees", new String[]{"Steak", "Grilled Chicken", "Salmon", "Burger"});
        menuData.put("Drinks", new String[]{"Water", "Soda", "Iced Tea", "Coffee"});

        setTitle("Table " + tableID + " - Menu Categories");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(253, 235, 208));
        setLayout(new BorderLayout(10, 10));

        JPanel categoryPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        categoryPanel.setOpaque(false);

        for (String category : menuData.keySet()) {
            JButton catBtn = new JButton(category);
            catBtn.setFont(new Font("Arial", Font.BOLD, 14));
            catBtn.addActionListener(e -> showItems(category));
            categoryPanel.add(catBtn);
        }

        itemPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        itemPanel.setOpaque(false);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);

        JButton backBtn = new JButton("Cancel / Back to Floor");
        backBtn.setBackground(new Color(139, 0, 0));
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(e -> {
            this.dispose();
            floorScreen.setVisible(true);
        });

        bottomPanel.add(backBtn);

        add(categoryPanel, BorderLayout.NORTH);
        add(new JScrollPane(itemPanel), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void showItems(String category) {
        itemPanel.removeAll();
        String[] items = menuData.get(category);

        for (String item : items) {
            JButton itemBtn = new JButton("Add " + item);
            itemBtn.setFont(new Font("Arial", Font.PLAIN, 14));
            itemBtn.addActionListener(e -> {
                System.out.println(">>> KITCHEN QUEUE: " + item + " for Table " + tableID);
                JOptionPane.showMessageDialog(this, item + " sent to kitchen queue.");
                this.dispose();
                floorScreen.setVisible(true);
            });
            itemPanel.add(itemBtn);
        }

        itemPanel.revalidate();
        itemPanel.repaint();
    }
}