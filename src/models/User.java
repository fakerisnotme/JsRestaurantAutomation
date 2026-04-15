package models;

public abstract class User {
    private String name;
    private String empID;
    private String password;
    private String role;

    public User(String name, String empID, String password, String role) {
        this.name = name;
        this.empID = empID;
        this.password = password;
        this.role = role;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmpID() { return empID; }
    public void setEmpID(String empID) { this.empID = empID; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}