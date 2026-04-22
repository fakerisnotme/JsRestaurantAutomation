package models;

public class MenuItem {
    private int itemID;
    private String name;
    private String category;
    private float price;

    public MenuItem(int itemID, String name, String category, float price) {
        this.itemID = itemID;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public int getItemID() { return itemID; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public float getPrice() { return price; }
}