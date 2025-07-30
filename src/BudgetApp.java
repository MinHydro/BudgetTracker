import java.util.NoSuchElementException;
import java.util.Scanner;
public class BudgetApp {
  
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    UserManager userManager = new UserManager();
    BudgetData data = new BudgetData();
    BudgetManager manager = new BudgetManager(data);

    userManager.handleLogin(scanner);
    showMenu(scanner, manager);

    scanner.close();
  }

  //user InterFace
  private static void showMenu(Scanner scanner, BudgetManager manager) {
    boolean running = true;
    String choice = "";

    System.out.println("Welcome to Monetize Tracker!");

    try {
        while (running) {
          System.out.println("\nPlease select from the following options:\n");
          System.out.println("1. Add Income");
          System.out.println("2. Add Expense");
          System.out.println("3. Add Saving Goal");
          System.out.println("4. Show Monthly Breakdown");
          System.out.println("5. Advance by 1 month");
          System.out.println("X. Exit\n");
          System.out.print("Enter your choice: ");

          choice = scanner.next().toUpperCase();
          System.out.println();

          switch (choice) {
            case "1" -> {
              addIncome(scanner, manager);
            }
            case "2" -> {} 
                // TODO: call manager method
            case "3" -> {}
                // TODO: call manager method
            case "4" -> {
                manager.showMonthlyBreakdown();
                }
            case "5" -> {
                manager.advanceOneMonth();
                }
            case "X" -> {
                System.out.println("Goodbye!");
                running = false;
                }
            default -> System.out.println("Invalid menu option. Please enter 1-5 or X to exit.");
          }
        }
      } catch (NoSuchElementException e) {
      System.out.println("Error reading input. Please try again.");
    }
  }


  private static void addIncome(Scanner scanner, BudgetManager manager) {
    System.out.print("Enter income source (e.g., Job, Freelance): ");
    String source = scanner.next();

    System.out.print("Enter income amount: ");
    double amount = scanner.nextDouble();

    manager.addIncome(source, amount);

    System.out.println("Income added successfully!");
  }

  //call manager method add expense
  private static void addExpense(Scanner scanner, BudgetManager manager){}





  //call manager method add monthly goal
  private static void addMonthlyGoal(Scanner scanner, BudgetManager manager){}

}
