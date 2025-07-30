import java.util.HashMap;

public class BudgetData {
  private HashMap<String, Double> incomes = new HashMap<>();
  private HashMap<String, Expense> expenses = new HashMap<>();
  private HashMap<String, Goal> goals = new HashMap<>();

  //Usage method 
  public void addIncome(String source, double amount) {
    incomes.put(source, amount);
  }

  public void addExpense(String name, Expense expense) {
    expenses.put(name, expense);
  }

  public void addGoal(String name, Goal goal) {
    goals.put(name, goal);
  }

  // Calcuate the total income
  public double getTotalIncome() {
    double total = 0.0;
    for (double income : incomes.values()) {
      total += income;
    }
    return total;
  }

  public HashMap<String, Expense> getExpenses() {
    return this.expenses;
}

public HashMap<String, Goal> getGoals() {
    return this.goals;
}

}
