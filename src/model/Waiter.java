package model;

public class Waiter extends User {
    public Waiter() {
        super();
        setRole("Waiter");
    }

    public Waiter(String username, String password) {
        super(username, password, "Waiter");
    }
}
