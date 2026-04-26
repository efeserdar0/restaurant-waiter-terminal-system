package model;

public class Admin extends User {
    public Admin() {
        super();
        setRole("Admin");
    }

    public Admin(String username, String password) {
        super(username, password, "Admin");
    }
}
