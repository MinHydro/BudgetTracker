import java.io.Serializable;
import java.util.HashMap;

public class BudgetData implements Serializable {
    private static final long serialVersionUID = 1L;

    private final HashMap<String, Double> incomes = new HashMap<>();
    private final HashMap<String, Expense> expenses = new HashMap<>();
    private final HashMap<String, Goal> goals = new HashMap<>();

    public void addIncome(String source, double amount) {
        incomes.put(source, incomes.getOrDefault(source, 0.0) + amount);
    }

    public void clearIncome() {
        incomes.clear();
    }

    public double getTotalIncome() {
        return incomes.values().stream().mapToDouble(Double::doubleValue).sum();
    }

    public HashMap<String, Double> getIncomes() {
        return incomes;
    }

    public void addExpense(String name, double amount, int duration) {
        expenses.put(name, new Expense(name, amount, duration));
    }

    public HashMap<String, Expense> getExpenses() {
        return expenses;
    }

    public void addGoal(String name, double amount, int duration) {
        goals.put(name, new Goal(name, amount, duration));
    }

    public HashMap<String, Goal> getGoals() {
        return goals;
    }
}
