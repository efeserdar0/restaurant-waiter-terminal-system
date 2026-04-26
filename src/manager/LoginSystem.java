package manager;

import exception.InvalidLoginException;
import model.Admin;
import model.User;
import model.Waiter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class LoginSystem {
    private final Path usersFilePath;

    public LoginSystem() {
        this.usersFilePath = Paths.get("storage", "users.txt");
    }

    public LoginSystem(String usersFilePath) {
        this.usersFilePath = Paths.get(usersFilePath);
    }

    public boolean register(String username, String password, String role) throws IOException {
        if (!isValidInput(username, password, role)) {
            return false;
        }

        createUsersFileIfNeeded();
        List<String> lines = Files.readAllLines(usersFilePath);

        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 1 && parts[0].equalsIgnoreCase(username)) {
                return false; // username already exists
            }
        }

        String userLine = username + "," + password + "," + role.toLowerCase();
        Files.write(usersFilePath, (userLine + System.lineSeparator()).getBytes(),
                StandardOpenOption.APPEND);
        return true;
    }

    public User login(String username, String password) throws IOException, InvalidLoginException {
        if (username == null || password == null) {
            throw new InvalidLoginException("Username veya password bos olamaz.");
        }

        createUsersFileIfNeeded();
        List<String> lines = Files.readAllLines(usersFilePath);

        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length != 3) {
                continue;
            }

            String savedUsername = parts[0];
            String savedPassword = parts[1];
            String savedRole = parts[2];

            if (savedUsername.equals(username) && savedPassword.equals(password)) {
                if (savedRole.equalsIgnoreCase("admin")) {
                    return new Admin(savedUsername, savedPassword);
                } else if (savedRole.equalsIgnoreCase("waiter")) {
                    return new Waiter(savedUsername, savedPassword);
                } else {
                    throw new InvalidLoginException("Gecersiz rol bulundu: " + savedRole);
                }
            }
        }

        throw new InvalidLoginException("Kullanici adi veya sifre hatali.");
    }

    private boolean isValidInput(String username, String password, String role) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        if (password == null || password.trim().isEmpty()) {
            return false;
        }
        if (role == null) {
            return false;
        }
        return role.equalsIgnoreCase("admin") || role.equalsIgnoreCase("waiter");
    }

    private void createUsersFileIfNeeded() throws IOException {
        Path parent = usersFilePath.getParent();
        if (parent != null && !Files.exists(parent)) {
            Files.createDirectories(parent);
        }
        if (!Files.exists(usersFilePath)) {
            Files.createFile(usersFilePath);
        }
    }
}
