package utils;

import models.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private static final String FILE_NAME = "employees.txt";

    public static List<User> loadEmployees() {
        List<User> users = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 6) {
                    String role = data[0];
                    String name = data[1];
                    String id = data[2];
                    String password = data[3];
                    String email = data[4];
                    String phone = data[5];

                    User user;
                    if (role.equals("Manager")) user = new Manager(name, id, password);
                    else if (role.equals("Waiter")) user = new Waiter(name, id, password);
                    else if (role.equals("KitchenStaff")) user = new KitchenStaff(name, id, password);
                    else user = new Busboy(name, id, password);

                    user.setEmail(email);
                    user.setPhone(phone);
                    users.add(user);
                }
            }
        } catch (IOException ignored) {}
        return users;
    }

    public static void saveEmployees(List<User> users) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (User u : users) {
                bw.write(u.getRole() + "," + u.getName() + "," + u.getEmpID() + "," +
                        u.getPassword() + "," + u.getEmail() + "," + u.getPhone());
                bw.newLine();
            }
        } catch (IOException ignored) {}
    }
}