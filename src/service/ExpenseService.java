package service;
import dao.ExpenseDAO;
import model.Expense;
import java.sql.SQLException;
import java.util.List;

public class ExpenseService {
    private final ExpenseDAO dao = new ExpenseDAO();

    public void addExpense(String title, double amount,
                           String category, String date, String note) {
        try {
            dao.addExpense(new Expense(0, title, amount, category, date, note));
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void showAll() {
        try {
            List<Expense> list = dao.getAllExpenses();
            if (list.isEmpty()) { System.out.println("No expenses found."); return; }
            System.out.println("\n--- All Expenses ---");
            list.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deleteExpense(int id) {
        try { dao.deleteExpense(id); }
        catch (SQLException e) { System.out.println("Error: " + e.getMessage()); }
    }

    public void showTotal() {
        try { System.out.printf("Total Spent: %.2f%n", dao.getTotalExpenses()); }
        catch (SQLException e) { System.out.println("Error: " + e.getMessage()); }
    }

    public void showByCategory(String category) {
        try {
            List<Expense> list = dao.getByCategory(category);
            if (list.isEmpty()) { System.out.println("No expenses found."); return; }
            list.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}