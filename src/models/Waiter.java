package models;

import java.util.ArrayList;
import java.util.List;

public class Waiter extends User {
    private List<String> assignedTables;

    public Waiter(String name, String empID, String password) {
        super(name, empID, password, "Waiter");
        this.assignedTables = new ArrayList<>();
    }

    public List<String> getAssignedTables() {
        return assignedTables;
    }

    public void assignTable(String table) {
        if (!assignedTables.contains(table)) {
            assignedTables.add(table);
        }
    }
}