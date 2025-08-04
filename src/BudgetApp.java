import java.util.NoSuchElementException;
import java.util.Scanner;

public class BudgetApp {

    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserManager userManager = new UserManager();

        // Handle user authentication and get logged-in user
        User currentUser = userManager.handleLogin(scanner);
        BudgetManager manager = new BudgetManager(currentUser.getBudgetData());

        showMenu(scanner, manager, userManager, currentUser);

        scanner.close();
    }

    private static void showMenu(Scanner scanner, BudgetManager manager, UserManager userManager, User currentUser) {
        boolean running = true;
        String choice;

        System.out.println("\nWelcome to your Budget Dashboard!");

        try {
            while (running) {
                System.out.println("\nPlease select from the following options:\n");
                System.out.println("1. Add Income");
                System.out.println("2. Add Expense");
                System.out.println("3. Add Saving Goal");
                System.out.println("4. Show Monthly Breakdown");
                System.out.println("5. Advance by 1 month");
                System.out.println("6. Show Goal Progress");
                System.out.println("X. Exit\n");
                System.out.print("Enter your choice: ");

                choice = scanner.nextLine().trim().toUpperCase();
                System.out.println();

                switch (choice) {
                    case "1" -> {
                        addIncome(scanner, manager);
                        userManager.saveUsers();
                    }
                    case "2" -> {
                        addExpense(scanner, manager);
                        userManager.saveUsers();
                    }
                    case "3" -> {
                        addMonthlyGoal(scanner, manager);
                        userManager.saveUsers();
                    }
                    case "4" -> manager.showMonthlyBreakdown(scanner);  // ✅ Fixed
                    case "5" -> {
                        manager.advanceOneMonth();
                        userManager.saveUsers();
                    }
                    case "6" -> manager.showGoalProgress(scanner);  // ✅ Fixed
                    case "X" -> {
                        userManager.logout();
                        running = false;
                    }
                    default -> System.out.println("Invalid menu option. Please enter 1-7 or X to exit.");
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("Error reading input. Please try again.");
        }
    }


    //
    private static void addIncome(Scanner scanner, BudgetManager manager) {
        System.out.print("Enter income source (e.g., Job, Freelance): ");
        String source = scanner.nextLine();

        double amount = 0.0;
        while (true) {
            System.out.print("Enter income amount: $");
            try {
                amount = Double.parseDouble(scanner.nextLine().trim());
                if (amount < 0) {
                    System.out.println("Amount cannot be negative. Please enter a positive number.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }

        manager.addIncome(source, amount);
        System.out.println("Income added successfully!");
    }

    private static void addExpense(Scanner scanner, BudgetManager manager) {
        System.out.print("Enter expense name: ");
        String name = scanner.nextLine();

        double amount = 0.0;
        int duration = 0;

        while (true) {
            System.out.print("Enter monthly amount: $");
            try {
                amount = Double.parseDouble(scanner.nextLine().trim());
                if (amount < 0) {
                    System.out.println("Amount cannot be negative. Please enter a positive number.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }

        while (true) {
            System.out.print("Enter duration in months: ");
            try {
                duration = Integer.parseInt(scanner.nextLine().trim());
                if (duration <= 0) {
                    System.out.println("Duration must be greater than 0. Please enter a positive number.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }

        manager.addExpense(name, amount, duration);
        System.out.println("Expense added successfully!");
    }

    private static void addMonthlyGoal(Scanner scanner, BudgetManager manager) {
        System.out.print("What is on your mind?: ");
        String goal = scanner.nextLine();

        double amount = 0.0;
        int months = 0;

        while (true) {
            System.out.print("Estimate how much money you will need to achieve this goal: $");
            try {
                amount = Double.parseDouble(scanner.nextLine().trim());
                if (amount <= 0) {
                    System.out.println("Amount must be greater than 0. Please enter a positive number.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }

        while (true) {
            System.out.print("How long (in months) do you think it will take to achieve this goal: ");
            try {
                months = Integer.parseInt(scanner.nextLine().trim());
                if (months <= 0) {
                    System.out.println("Duration must be greater than 0. Please enter a positive number.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }

        manager.addGoal(goal, amount, months);
        System.out.println("Goal added successfully!");
    }

    
}
