import java.io.Serializable;

public class Goal implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private double totalAmount;
    private int monthsRemaining;
    private double savedAmount;

    public Goal(String name, double totalAmount, int monthsRemaining) {
        this.name = name;
        this.totalAmount = totalAmount;
        this.monthsRemaining = monthsRemaining;
        this.savedAmount = 0;
    }

    public String getName() {
        return name;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public int getMonthsRemaining() {
        return monthsRemaining;
    }

    public boolean isExpired() {
        return savedAmount >= totalAmount;
    }

    public void reduceMonth() {
        if (monthsRemaining > 0) {
            monthsRemaining--;
        }
    }

    public double getMonthlyAmount() {
        return monthsRemaining <= 0 ? 0 : (totalAmount - savedAmount) / monthsRemaining;
    }

    public void addSavings(double amount) {
        savedAmount += amount;
        if (savedAmount > totalAmount) {
            savedAmount = totalAmount;
        }
    }

    public double getSavedAmount() {
        return savedAmount;
    }

    public void extendDuration(int months) {
        monthsRemaining += months;
    }

    public double getRemainingAmount() {
        return totalAmount - savedAmount;
    }
}
