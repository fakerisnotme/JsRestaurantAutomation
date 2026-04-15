package models;

import java.util.ArrayList;
import java.util.List;

public class Table {
    private String tableID;
    private String status; // Can be: "Ready", "Occupied", "Dirty"
    private int capacity;
    private List<String> joinedTableIDs; // Tracks tables joined for large parties

    public Table(String tableID, int capacity) {
        this.tableID = tableID;
        this.status = "Ready"; // Default status when a table is created
        this.capacity = capacity;
        this.joinedTableIDs = new ArrayList<>();
    }

    public String getTableID() { return tableID; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public void addSeats(int extraSeats) {
        this.capacity += extraSeats;
    }

    public List<String> getJoinedTables() { return joinedTableIDs; }
    public void joinWithTable(String otherTableID) {
        if (!joinedTableIDs.contains(otherTableID) && !this.tableID.equals(otherTableID)) {
            joinedTableIDs.add(otherTableID);
        }
    }
}