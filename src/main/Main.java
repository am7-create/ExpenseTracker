package main;
import service.ExpenseService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseService service = new ExpenseService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Expense Tracker =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. View Total Spending");
            System.out.println("5. Filter by Category");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: {
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Amount: ");
                    double amount = sc.nextDouble(); sc.nextLine();
                    System.out.print("Category (Food/Travel/Bills/Other): ");
                    String cat = sc.nextLine();
                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();
                    System.out.print("Note (optional): ");
                    String note = sc.nextLine();
                    service.addExpense(title, amount, cat, date, note);
                    break;
                }
                case 2: service.showAll(); break;
                case 3: {
                    System.out.print("Enter ID to delete: ");
                    service.deleteExpense(sc.nextInt()); break;
                }
                case 4: service.showTotal(); break;
                case 5: {
                    System.out.print("Enter category: ");
                    service.showByCategory(sc.nextLine()); break;
                }
                case 0:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}