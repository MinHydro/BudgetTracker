import java.util.HashMap;
import java.util.Scanner;

public class BudgetManager {
    private final BudgetData data;
    private double carryOverBalance = 0;

    public BudgetManager(BudgetData data) {
        this.data = data;
    }

    public void addIncome(String source, double amount) {
        data.addIncome(source, amount);
    }

    public void addExpense(String name, double amount, int duration) {
        data.addExpense(name, amount, duration);
    }

    public void addGoal(String name, double amount, int duration) {
        data.addGoal(name, amount, duration);
    }


    //Most important strucuture
    public void showMonthlyBreakdown(Scanner scanner) {
        double totalIncome = data.getTotalIncome();
        double totalExpenses = 0;
        double totalGoals = 0;

        System.out.println("\n=== Monthly Expense Breakdown ===");
        System.out.println("Total Income This Session: $" + String.format("%.2f", totalIncome));

        HashMap<String, Expense> expenses = data.getExpenses();
        for (Expense expense : expenses.values()) {
            if (!expense.isExpired()) {
                double amt = expense.getMonthlyAmount();
                System.out.println("Expense: " + expense.getName() + " $" + String.format("%.2f", amt));
                totalExpenses += amt;
            }
        }

        HashMap<String, Goal> goals = data.getGoals();
        for (Goal goal : goals.values()) {
            if (!goal.isExpired()) {
                double amt = goal.getMonthlyAmount();
                System.out.println("Goal: " + goal.getName() + " $" + String.format("%.2f", amt));
                totalGoals += amt;
            }
        }

        double totalDeduct = totalExpenses + totalGoals;
        double projected = carryOverBalance + totalIncome - totalDeduct;

        System.out.println("Total Expenses: $" + String.format("%.2f", totalExpenses));
        System.out.println("Total Goals: $" + String.format("%.2f", totalGoals));
        System.out.println("Total Monthly Deduction: $" + String.format("%.2f", totalDeduct));
        System.out.println("Projected Remaining: $" + String.format("%.2f", projected));

        System.out.println();


        //remove item inside monthly breakdown
        while (true) { 
            System.out.println("\n Would you like to remove an item? (y/n)");
            String choice = scanner.nextLine().trim();
            
            if(!choice.equals("y")) break;
            if(data.getExpenses().isEmpty() && data.getGoals().isEmpty()) {
                System.out.println("There are no more expense or goals to remove.");
                break;
            }

            System.out.println("Enter type to remove (expense/goal): ");
            String type = scanner.nextLine().trim().toLowerCase();

            if (!type.equals("expense") && !type.equals("goal")) {
                System.out.println("Invalid choice. Please enter either 'expense' or 'goal'.");
                continue;
            }

            System.out.println("\nEnter name of the " + type + " to remove: ");
            String name = scanner.nextLine().trim();

            boolean success = removeItem(type, name);
            if(success){
                System.out.println(type + " removed.");
            }
            else{
                System.out.println(type + " not found or already removed.");
            }
        }

        System.out.print("\nPress Enter to return to main menu...");
        scanner.nextLine();
    } 

    public void advanceOneMonth() {
        double income = data.getTotalIncome();
        double availableFunds = carryOverBalance + income;

        // Deduct expenses
        for (Expense expense : data.getExpenses().values()) {
            if (!expense.isExpired()) {
                double amt = expense.getMonthlyAmount();
                if (availableFunds >= amt) {
                    availableFunds -= amt;
                    expense.reduceMonth();
                }
            }
        }

        // Deduct savings goals (if enough remaining)
        for (Goal goal : data.getGoals().values()) {
            if (!goal.isExpired()) {
                double amt = goal.getMonthlyAmount();
                if (availableFunds >= amt) {
                    availableFunds -= amt;
                    goal.addSavings(amt);
                    goal.reduceMonth();
                } else {
                    goal.extendDuration(1);
                }
            }
        }

        this.carryOverBalance = availableFunds;
        data.clearIncome();
        System.out.println("Advanced one month. All deductions processed.");
    }

    public void showGoalProgress(Scanner scanner) {
        HashMap<String, Goal> goals = data.getGoals();
        if (goals.isEmpty()) {
            System.out.println("You have no active saving goals.");
        } else {
            System.out.println("===== Saving Goals Progress =====");
            for (Goal goal : goals.values()) {
                double total = goal.getTotalAmount();
                int monthsLeft = goal.getMonthsRemaining();
                double saved = goal.getSavedAmount();
                double remaining = total - saved;
                double monthly = goal.getMonthlyAmount();

                System.out.println("Goal: " + goal.getName());
                System.out.println(" - Total Needed: $" + String.format("%.2f", total));
                System.out.println(" - Saved: $" + String.format("%.2f", saved));
                System.out.println(" - Months Remaining: " + monthsLeft);
                System.out.println(" - Monthly Savings Needed: $" + String.format("%.2f", monthly));
                System.out.println(" - Remaining: $" + String.format("%.2f", remaining));
                System.out.println("------------------------------------");

            }
        }   
        while (true) { 
            if(data.getGoals().isEmpty()) {
                break;
            }
        
            System.out.println("\n Would you like to remove a goal? (y/n)");
            String choice = scanner.nextLine().trim();
            
            if(!choice.equals("y")) break;
            

            System.out.println("\nEnter name of goal want to remove: ");
            String name = scanner.nextLine().trim();

            boolean success = removeItem("goal", name);
            if(success){
                System.out.println("goal removed.");
            }
            else{
                System.out.println("goal not found or already removed.");
            }
        }
    System.out.print("\nPress Enter to return to main menu...");
    scanner.nextLine();
    }


    /**
    * Remove an item from the data storage.
    * @param type the string type of item need to remove
    * @param name the string of the name with the key to be remove.
    * @precondition both of the parameters are not null.
    * @throws IllegalArgumentException when the array is unsorted.
    */
    public boolean removeItem(String type, String name) {
        if(type == null || name == null || name.trim().isEmpty()) {
            return false;
        }
        String normalizedType = type.trim().toLowerCase();
        String normalizedName = name.trim();
        

        switch (normalizedType) {
            case "expense" -> {
                HashMap<String, Expense> expenses = data.getExpenses();
                //check if the expense exists
                if (expenses.containsKey(normalizedName)) {
                    expenses.remove(normalizedName);
                    return true;
                }
            }
            case "goal" -> {
                HashMap<String, Goal> goals = data.getGoals();
                //check if the goal exists
                if (goals.containsKey(normalizedName)) {
                    goals.remove(normalizedName);
                    return true;
                }
            }
            default -> {
                return false;
            }
        }
    
        return false;
    }
}
