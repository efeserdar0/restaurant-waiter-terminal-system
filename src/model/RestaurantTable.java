package model;

public class RestaurantTable {
    private int tableNumber;
    private String status; // bos, dolu, rezervli

    public RestaurantTable() {
        this.status = "bos";
    }

    public RestaurantTable(int tableNumber, String status) {
        this.tableNumber = tableNumber;
        this.status = status;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void markAsEmpty() {
        this.status = "bos";
    }

    public void markAsOccupied() {
        this.status = "dolu";
    }

    public void markAsReserved() {
        this.status = "rezervli";
    }
}
