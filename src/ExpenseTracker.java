import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseTracker {
    private List<Expense> expenses;
    private final String FILE_NAME = "expenses.txt";

    public ExpenseTracker() {
        expenses = new ArrayList<>();
        loadExpenses();
    }

    public void addExpense(String category, double amount, LocalDate date) {
        Expense expense = new Expense(category, amount, date);
        expenses.add(expense);
        saveExpenses();
    }

    public List<Expense> getExpenses() {
        return expenses;
    }

    public double getTotal() {
        return expenses.stream().mapToDouble(Expense::getAmount).sum();
    }

    private void saveExpenses() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Expense e : expenses) {
                writer.write(e.getDate() + "," + e.getCategory() + "," + e.getAmount());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("❌ Error saving expenses.");
        }
    }

    private void loadExpenses() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                LocalDate date = LocalDate.parse(parts[0]);
                String category = parts[1];
                double amount = Double.parseDouble(parts[2]);
                expenses.add(new Expense(category, amount, date));
            }
        } catch (IOException e) {
            System.out.println("❌ Error loading expenses.");
        }
    }
}
