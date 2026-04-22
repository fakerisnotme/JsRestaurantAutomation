package models;

public class User {
    private String name;
    private String empID;
    private String password;
    private String role;
    private String email;
    private String phone;

    public User(String name, String empID, String password, String role) {
        this.name = name;
        this.empID = empID;
        this.password = password;
        this.role = role;
        this.email = "";
        this.phone = "";
    }

    public String getName() { return name; }
    public String getEmpID() { return empID; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}