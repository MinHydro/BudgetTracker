import java.util.HashMap;
import java.util.Map;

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

    public void showMonthlyBreakdown() {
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

    public void showGoalProgress() {
        Map<String, Goal> goals = data.getGoals();
        if (goals.isEmpty()) {
            System.out.println("You have no active saving goals.");
            return;
        }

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
}
