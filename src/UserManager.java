import java.io.*;
import java.util.HashMap;
import java.util.Scanner;

public class UserManager {
    private HashMap<String, User> users = new HashMap<>();
    private static final String USER_DATA_FILE = "users.dat";
    private User currentUser;

    public UserManager() {
        loadUsers();
    }

    @SuppressWarnings("unchecked")
    public void loadUsers() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(USER_DATA_FILE))) {
            users = (HashMap<String, User>) ois.readObject();
            System.out.println("User data loaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("No existing user data found. Starting fresh.");
            users = new HashMap<>();
        } catch (Exception e) {
            System.out.println("Error loading user data: " + e.getMessage());
            users = new HashMap<>();
        }
    }

    public void saveUsers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USER_DATA_FILE))) {
            oos.writeObject(users);
            System.out.println("User data saved successfully.");
        } catch (IOException e) {
            System.out.println("Failed to save user data: " + e.getMessage());
        }
    }

    public boolean userExists(String email) {
        return users.containsKey(email);
    }

    public void addUser(User user) {
        users.put(user.getEmail(), user);
        saveUsers();
    }

    public User getUser(String email) {
        return users.get(email);
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean validatePassword(String email, String password) {
        User user = users.get(email);
        return user != null && user.getPassword().equals(password);
    }

    public User handleLogin(Scanner scanner) {
        System.out.println("=== Welcome to Monetize Tracker ===");
        while (true) {
            System.out.print("Enter your email: ");
            String email = scanner.nextLine().trim();

            if (email.isEmpty()) {
                System.out.println("Email cannot be empty. Please try again.");
                continue;
            }

            System.out.print("Enter your password: ");
            String password = scanner.nextLine().trim();

            if (password.isEmpty()) {
                System.out.println("Password cannot be empty. Please try again.");
                continue;
            }

            if (userExists(email)) {
                if (validatePassword(email, password)) {
                    currentUser = getUser(email);
                    System.out.println("Login successful! Welcome back");
                    return currentUser;
                } else {
                    System.out.println("Invalid password. Please try again.");
                }
            } else {
                System.out.print("User not found. Create new account? (y/n): ");
                String choice = scanner.nextLine().trim().toLowerCase();
                if (choice.equals("y") || choice.equals("yes")) {
                    User newUser = new User(email, password);
                    addUser(newUser);
                    currentUser = newUser;
                    System.out.println("Account created successfully! Welcome, " + email);
                    return currentUser;
                } else {
                    System.out.println("Please try logging in again with existing credentials.");
                }
            }
        }
    }

    public void logout() {
        if (currentUser != null) {
            saveUsers();
            System.out.println("Logged out successfully. Goodbye, " + currentUser.getEmail());
            currentUser = null;
        }
    }
}
