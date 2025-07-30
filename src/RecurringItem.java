public interface RecurringItem {
  public String getName();
  public double getTotalAmount();
  public int getMonthsRemaining();
  public double getMonthlyAmount();
  public boolean isExpired();
  void reduceMonth();

  
}
