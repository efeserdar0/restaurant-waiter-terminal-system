package model;

public class Product extends MenuItem {
    public Product() {
    }

    public Product(String name, double price) {
        super(name, price);
    }

    @Override
    public String displayInfo() {
        return "Product: " + getName() + " - Price: " + getPrice();
    }
}
