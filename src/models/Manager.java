package models;

public class Manager extends User {
    public Manager(String name, String empID, String password) {
        super(name, empID, password, "Manager");
    }
}