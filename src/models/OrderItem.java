package models;

public class OrderItem {
    private int seatNumber;
    private String modification;
    private MenuItem menuItem;
    private int quantity;

    public OrderItem(int seatNumber, String modification, MenuItem menuItem, int quantity) {
        this.seatNumber = seatNumber;
        this.modification = modification;
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    public int getSeatNumber() { return seatNumber; }
    public String getModification() { return modification; }
    public MenuItem getMenuItem() { return menuItem; }
    public int getQuantity() { return quantity; }

    public float getPrice() { return menuItem.getPrice() * quantity; }
}