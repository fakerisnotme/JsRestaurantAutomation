package ui;

import models.User;
import utils.FileHandler;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class EmployeeManagementScreen extends JFrame {
    private JTable employeeTable;
    private DefaultTableModel tableModel;
    private JButton addEmployeeButton;
    private JButton backButton;
    private List<User> currentEmployees; // Keeps track of the data behind the table

    public EmployeeManagementScreen() {
        setTitle("J's Corner Restaurant - Employee Management");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(253, 235, 208));
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        JLabel titleLabel = new JLabel("Employee Management", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(139, 0, 0));

        addEmployeeButton = new JButton("+ Add Employee");
        addEmployeeButton.setBackground(new Color(139, 0, 0));
        addEmployeeButton.setForeground(Color.WHITE);

        topPanel.add(titleLabel, BorderLayout.CENTER);
        topPanel.add(addEmployeeButton, BorderLayout.WEST);
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String[] columnNames = {"Name", "Role", "Employee ID", "Action"};
        tableModel = new DefaultTableModel(columnNames, 0);
        employeeTable = new JTable(tableModel);

        // Prevent editing the table directly
        employeeTable.setDefaultEditor(Object.class, null);
        employeeTable.setBackground(new Color(255, 248, 220));
        employeeTable.getTableHeader().setBackground(new Color(222, 184, 135));

        JScrollPane scrollPane = new JScrollPane(employeeTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);
        backButton = new JButton("Back to Dashboard");
        backButton.setBackground(new Color(139, 0, 0));
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(e -> this.dispose());
        bottomPanel.add(backButton);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // --- NEW: Button and Click Actions ---

        // Open the form to ADD a new employee
        addEmployeeButton.addActionListener(e -> {
            new EmployeeDetailScreen(this).setVisible(true);
        });

        // Double-click a row to EDIT an employee
        employeeTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) { // Detect double-click
                    int selectedRow = employeeTable.getSelectedRow();
                    if (selectedRow != -1) {
                        User selectedUser = currentEmployees.get(selectedRow);
                        new EmployeeDetailScreen(EmployeeManagementScreen.this, selectedUser).setVisible(true);
                    }
                }
            }
        });

        refreshTableData();
    }

    // Made public so EmployeeDetailScreen can trigger it after saving
    public void refreshTableData() {
        tableModel.setRowCount(0);
        currentEmployees = FileHandler.loadEmployees();

        for (User emp : currentEmployees) {
            Object[] rowData = {
                    emp.getName(),
                    emp.getRole(),
                    emp.getEmpID(),
                    "Double-Click to Edit" // Updated instruction
            };
            tableModel.addRow(rowData);
        }
    }
}