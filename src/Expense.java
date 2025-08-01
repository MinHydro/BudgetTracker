import java.io.Serializable;

public class Expense implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private double amount;
    private int monthsRemaining;

    public Expense(String name, double amount, int months) {
        this.name = name;
        this.amount = amount;
        this.monthsRemaining = months;
    }

    public String getName() {
        return name;
    }

    public double getMonthlyAmount() {
        return amount;
    }

    public boolean isExpired() {
        return monthsRemaining <= 0;
    }

    public void reduceMonth() {
        if (monthsRemaining > 0) monthsRemaining--;
    }

    public int getMonthsRemaining() {
        return monthsRemaining;
    }
}
