import java.util.HashMap;
import java.util.Scanner;

public class UserManager {
    @SuppressWarnings("FieldMayBeFinal")
    private HashMap<String, String> users = new HashMap<>();

    // Check if the user exists and password matches
    public boolean login(String email, String password) {
        if (users.containsKey(email)) {
            return users.get(email).equals(password);
        }
        return false;
    }

    // Create a new account if email is not already taken
    public boolean createAccount(String email, String password) {
        if (users.containsKey(email)) {
            return false; // Email already exists
        }
        users.put(email, password);
        return true;
    }

    // Simple login flow using scanner
    public void handleLogin(Scanner scanner) {
        System.out.print("Enter your email: ");
        String email = scanner.nextLine();

        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        if (login(email, password)) {
            System.out.println("Login successful! Welcome back, " + email);
        } else {
            System.out.println("No account found with that email.");
            System.out.print("Would you like to create a new account? (yes/no): ");
            String choice = scanner.nextLine().trim().toLowerCase();

            if (choice.equals("yes")) {
                if (createAccount(email, password)) {
                    System.out.println("Account created successfully! You can now log in.");
                } else {
                    System.out.println("Failed to create account. Email might already be in use.");
                }
            } else {
                System.out.println("Exiting login process.");
            }
        }
    }
}
