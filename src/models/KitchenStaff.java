package models;

public class KitchenStaff extends User {
    public KitchenStaff(String name, String empID, String password) {
        super(name, empID, password, "KitchenStaff");
    }
}