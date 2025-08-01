import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private String email;
    private String password;
    private BudgetData budgetData;

    public User(String email, String password) {
        this.email = email;
        this.password = password;
        this.budgetData = new BudgetData();
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public BudgetData getBudgetData() {
        return budgetData;
    }
}
