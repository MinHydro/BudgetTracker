public abstract class AbstractRecurringItem implements RecurringItem {
    protected String name;
    protected double totalAmount;
    protected int duration;
    

    public AbstractRecurringItem(String name, double totalAmount, int duration) {
        this.name = name;
        this.totalAmount = totalAmount;
        this.duration = duration;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public double getTotalAmount() {
        return this.totalAmount;
    }

    @Override
    public int getMonthsRemaining() {
        return this.duration;
    }

    @Override
    public double getMonthlyAmount() {
        if (duration <= 0) return 0.0;
        return totalAmount / duration;
    }

    @Override
    public boolean isExpired() {
        return duration <= 0;
    }

    @Override
    public void reduceMonth() {
        duration--;
    }
    
}
