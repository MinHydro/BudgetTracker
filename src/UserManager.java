import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Scanner;

public class UserManager {
    private HashMap<String, User> users = new HashMap<>();
    private static final String DATA_DIR_NAME = "MonetizeTracker";
    private static final String USER_DATA_FILE = "users.dat";
    private final String dataFilePath;
    private User currentUser;

    public UserManager() {
        // Create data directory path based on OS
        dataFilePath = getDataFilePath();
        createDataDirectory();
        loadUsers();
    }

    /**
     * Gets the appropriate data file path based on the operating system
     * @return Full path to the data file
     */
    private String getDataFilePath() {
        String os = System.getProperty("os.name").toLowerCase();
        String userHome = System.getProperty("user.home");
        String dataDir;

        if (os.contains("win")) {
            // Windows: Use AppData/Local
            String appData = System.getenv("LOCALAPPDATA");
            if (appData != null) {
                dataDir = appData + File.separator + DATA_DIR_NAME;
            } else {
                dataDir = userHome + File.separator + "AppData" + File.separator + "Local" + File.separator + DATA_DIR_NAME;
            }
        } else if (os.contains("mac")) {
            // macOS: Use ~/Library/Application Support
            dataDir = userHome + File.separator + "Library" + File.separator + "Application Support" + File.separator + DATA_DIR_NAME;
        } else {
            // Linux/Unix: Use ~/.local/share
            String xdgDataHome = System.getenv("XDG_DATA_HOME");
            if (xdgDataHome != null) {
                dataDir = xdgDataHome + File.separator + DATA_DIR_NAME;
            } else {
                dataDir = userHome + File.separator + ".local" + File.separator + "share" + File.separator + DATA_DIR_NAME;
            }
        }

        return dataDir + File.separator + USER_DATA_FILE;
    }

    /**
     * Creates the data directory if it doesn't exist
     */
    private void createDataDirectory() {
        try {
            Path dataPath = Paths.get(dataFilePath).getParent();
            if (!Files.exists(dataPath)) {
                Files.createDirectories(dataPath);
                System.out.println("Created data directory: " + dataPath);
            }
        } catch (IOException e) {
            System.err.println("Warning: Could not create data directory. Using current directory as fallback.");
            System.err.println("Error: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadUsers() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(dataFilePath))) {
            users = (HashMap<String, User>) ois.readObject();
            System.out.println("User data loaded successfully from: " + dataFilePath);
        } catch (FileNotFoundException e) {
            System.out.println("No existing user data found. Starting fresh.");
            System.out.println("Data will be saved to: " + dataFilePath);
            users = new HashMap<>();
        } catch (Exception e) {
            System.out.println("Error loading user data: " + e.getMessage());
            users = new HashMap<>();
        }
    }

    public void saveUsers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(dataFilePath))) {
            oos.writeObject(users);
            System.out.println("User data saved successfully to: " + dataFilePath);
        } catch (IOException e) {
            System.out.println("Failed to save user data: " + e.getMessage());
            
            // Fallback: try to save in current directory with a warning
            try (ObjectOutputStream fallbackOos = new ObjectOutputStream(new FileOutputStream(USER_DATA_FILE))) {
                fallbackOos.writeObject(users);
                System.out.println("WARNING: Data saved to current directory as fallback. Remember to add users.dat to .gitignore!");
            } catch (IOException fallbackE) {
                System.err.println("Critical: Failed to save user data anywhere: " + fallbackE.getMessage());
            }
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

    /**
     * Get the current data file path (useful for debugging)
     * @return The path where user data is stored
     */
    public String getCurrentDataFilePath() {
        return dataFilePath;
    }
}