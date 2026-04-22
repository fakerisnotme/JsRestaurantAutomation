package ui;

import models.*;
import utils.FileHandler;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class EmployeeDetailScreen extends JFrame {
    private JTextField nameField, emailField, phoneField, idField, passwordField;
    private JComboBox<String> roleDropdown;
    private EmployeeManagementScreen parentScreen;
    private String originalId;

    public EmployeeDetailScreen(EmployeeManagementScreen parent) {
        this.parentScreen = parent;
        this.originalId = null;
        setupUI("Employee Registration");
    }

    public EmployeeDetailScreen(EmployeeManagementScreen parent, User existingUser) {
        this.parentScreen = parent;
        this.originalId = existingUser.getEmpID();
        setupUI("Employee Detail");

        nameField.setText(existingUser.getName());
        emailField.setText(existingUser.getEmail());
        phoneField.setText(existingUser.getPhone());
        idField.setText(existingUser.getEmpID());
        passwordField.setText(existingUser.getPassword());
        roleDropdown.setSelectedItem(existingUser.getRole());
    }

    private void setupUI(String title) {
        setTitle("J's Corner Restaurant - " + title);
        setSize(450, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(253, 235, 208));

        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 15));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Email Address:"));
        emailField = new JTextField();
        panel.add(emailField);

        panel.add(new JLabel("Contact Number:"));
        phoneField = new JTextField();
        panel.add(phoneField);

        panel.add(new JLabel("Role:"));
        String[] roles = {"Manager", "Waiter", "KitchenStaff", "Busboy"};
        roleDropdown = new JComboBox<>(roles);
        panel.add(roleDropdown);

        panel.add(new JLabel("Employee ID:"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Password:"));
        passwordField = new JTextField();
        panel.add(passwordField);

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBackground(new Color(139, 0, 0));
        cancelButton.setForeground(Color.WHITE);

        JButton saveButton = new JButton("Save");
        saveButton.setBackground(new Color(34, 139, 34));
        saveButton.setForeground(Color.WHITE);

        panel.add(cancelButton);
        panel.add(saveButton);

        add(new JLabel(title, SwingConstants.CENTER), BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        cancelButton.addActionListener(e -> this.dispose());
        saveButton.addActionListener(e -> saveEmployee());
    }

    private void saveEmployee() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String id = idField.getText().trim();
        String password = passwordField.getText().trim();
        String role = (String) roleDropdown.getSelectedItem();

        if (name.isEmpty() || id.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields.");
            return;
        }

        User newUser;
        if (role.equals("Manager")) newUser = new Manager(name, id, password);
        else if (role.equals("Waiter")) newUser = new Waiter(name, id, password);
        else if (role.equals("KitchenStaff")) newUser = new KitchenStaff(name, id, password);
        else newUser = new Busboy(name, id, password);

        newUser.setEmail(email);
        newUser.setPhone(phone);

        List<User> users = FileHandler.loadEmployees();

        if (originalId != null) {
            users.removeIf(u -> u.getEmpID().equals(originalId));
        }

        users.add(newUser);
        FileHandler.saveEmployees(users);

        parentScreen.refreshTableData();
        this.dispose();
    }
}