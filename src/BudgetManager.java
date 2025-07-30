import java.util.HashMap;

public class BudgetManager {
  private final BudgetData data;

  public BudgetManager(BudgetData data) {
    this.data = data;
  }

  public void showMonthlyBreakdown() {
    double totalIncome = data.getTotalIncome();
    double totalExpense = 0.0;

    System.out.println("\n=== Monthly Expense Breakdown ===");
    System.out.println("Total Income: $" + totalIncome);

    HashMap<String, Expense> expenses = data.getExpenses();
    for (Expense expense : expenses.values()) {
        if (expense.isExpired()) continue;

        double monthlyAmount = expense.getMonthlyAmount();
        String name = expense.getName();

        System.out.println("Expense: " + name + " → $" + monthlyAmount);
        totalExpense += monthlyAmount;
    }

    System.out.println("Total Monthly Expenses: $" + totalExpense);

    double remaining = totalIncome - totalExpense;
    System.out.println("Remaining After Expenses: $" + remaining);

    // Saving Goals section
    double totalGoals = 0.0;
    HashMap<String, Goal> goals = data.getGoals();

    System.out.println("\n=== Monthly Saving Goals ===");

    for (Goal goal : goals.values()) {  
      if (goal.isExpired()) continue;

      double monthlyAmount = goal.getMonthlyAmount();
      String name = goal.getName();

      if (remaining >= monthlyAmount) {
        System.out.println("Goal: " + name + " → $" + monthlyAmount);
        totalGoals += monthlyAmount;
        remaining -= monthlyAmount;
      } else {
        System.out.println("Goal: " + name + " → Skipped (not enough funds)");
      }
    }

    System.out.println("Total Saved Toward Goals: $" + totalGoals);
    System.out.println("Final Remaining After Goals: $" + remaining);
  }

  public void advanceOneMonth(){
    //reduce month for all expense
    HashMap<String, Expense> expenses = data.getExpenses();
    for (Expense expense : expenses.values()) {
      if(!expense.isExpired()){
        expense.reduceMonth();
      }
    }
    //reduce month for goals as well
    HashMap<String, Goal> goals = data.getGoals();
    for (Goal goal : goals.values()) {
      if(!goal.isExpired()){
        goal.reduceMonth();
      }
    }

    System.out.println("Advanced by 1 month. All durations updated");
  }

    public BudgetData getData() {
        return data;
    }

  //call BudgetData to add income
    public void addIncome(String source, double amount) {
    data.addIncome(source, amount);
}
}
