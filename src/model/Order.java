package model;

import interfaces.PriceCalculatable;
import java.util.ArrayList;
import java.util.List;

public class Order implements PriceCalculatable {
    private int orderId;
    private RestaurantTable table;
    private List<OrderItem> items;
    private boolean closed;

    public Order() {
        this.items = new ArrayList<>();
        this.closed = false;
    }

    public Order(int orderId, RestaurantTable table) {
        this.orderId = orderId;
        this.table = table;
        this.items = new ArrayList<>();
        this.closed = false;

        if (this.table != null) {
            this.table.markAsOccupied();
        }
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public RestaurantTable getTable() {
        return table;
    }

    public void setTable(RestaurantTable table) {
        this.table = table;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public boolean isClosed() {
        return closed;
    }

    public void addProduct(Product product, int quantity) {
        if (closed || product == null || quantity <= 0) {
            return;
        }

        for (OrderItem item : items) {
            if (item.getProduct() != null
                    && item.getProduct().getName().equalsIgnoreCase(product.getName())) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }

        items.add(new OrderItem(product, quantity));
    }

    public void removeProduct(String productName) {
        if (closed || productName == null) {
            return;
        }

        for (int i = 0; i < items.size(); i++) {
            OrderItem item = items.get(i);
            if (item.getProduct() != null
                    && item.getProduct().getName().equalsIgnoreCase(productName)) {
                items.remove(i);
                break;
            }
        }
    }

    @Override
    public double calculateTotalPrice() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getSubTotal();
        }
        return total;
    }

    public void closeOrder() {
        this.closed = true;
        if (table != null) {
            table.markAsEmpty();
        }
    }
}
