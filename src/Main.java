import models.Manager;
import models.User;
import utils.FileHandler;
import ui.LoginScreen;

import javax.swing.SwingUtilities;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        File file = new File("employees.txt");
        if (!file.exists() || file.length() == 0) {
            List<User> startupList = new ArrayList<>();
            startupList.add(new Manager("Austin Kennedy", "admin", "password"));
            FileHandler.saveEmployees(startupList);
        }

        // Launch the App starting at the Login Screen
        SwingUtilities.invokeLater(() -> {
            new LoginScreen().setVisible(true);
        });
    }
}