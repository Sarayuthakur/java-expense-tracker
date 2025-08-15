import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class MainUI extends JFrame {
    private ExpenseTracker tracker;
    private JTable table;
    private DefaultTableModel model;
    private JLabel totalLabel;

    public MainUI() {
        tracker = new ExpenseTracker();

        setTitle("Expense Tracker");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Table
        model = new DefaultTableModel(new String[]{"Date", "Category", "Amount"}, 0);
        table = new JTable(model);
        loadTable();

        // Input fields
        JTextField categoryField = new JTextField();
        JTextField amountField = new JTextField();
        JTextField dateField = new JTextField(LocalDate.now().toString());

        JButton addButton = new JButton("Add Expense");
        addButton.addActionListener(e -> {
            try {
                String category = categoryField.getText();
                double amount = Double.parseDouble(amountField.getText());
                LocalDate date = LocalDate.parse(dateField.getText());

                tracker.addExpense(category, amount, date);
                model.addRow(new Object[]{date, category, amount});
                updateTotal();

                categoryField.setText("");
                amountField.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input. Try again.");
            }
        });

        totalLabel = new JLabel();
        updateTotal();

        // Layout
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.add(new JLabel("Category:"));
        inputPanel.add(categoryField);
        inputPanel.add(new JLabel("Amount:"));
        inputPanel.add(amountField);
        inputPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        inputPanel.add(dateField);
        inputPanel.add(addButton);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(inputPanel, BorderLayout.NORTH);
        add(totalLabel, BorderLayout.SOUTH);
    }

    private void loadTable() {
        for (Expense e : tracker.getExpenses()) {
            model.addRow(new Object[]{e.getDate(), e.getCategory(), e.getAmount()});
        }
    }

    private void updateTotal() {
        totalLabel.setText("💰 Total Expenses: ₹" + tracker.getTotal());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainUI().setVisible(true));
    }
}
