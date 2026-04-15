package utils;

import models.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private static final String FILE_NAME = "employees.txt";

    public static void saveEmployees(List<User> users) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (User user : users) {
                writer.write(user.getName() + "," + user.getEmpID() + "," + user.getPassword() + "," + user.getRole());
                writer.newLine();
            }
            System.out.println("Employees saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving employees: " + e.getMessage());
        }
    }

    public static List<User> loadEmployees() {
        List<User> users = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return users;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length >= 4) {
                    String name = parts[0];
                    String id = parts[1];
                    String password = parts[2];
                    String role = parts[3];

                    if (role.equals("Manager")) {
                        users.add(new Manager(name, id, password));
                    } else if (role.equals("Waiter")) {
                        users.add(new Waiter(name, id, password));
                    } else if (role.equals("KitchenStaff")) {
                        users.add(new KitchenStaff(name, id, password));
                    } else if (role.equals("Busboy")) {
                        users.add(new Busboy(name, id, password));
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading employees: " + e.getMessage());
        }
        return users;
    }
}