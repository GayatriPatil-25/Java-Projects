import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    public void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
            JOptionPane.showMessageDialog(null, "✅ ₹" + amount + " Deposited Successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "❌ Invalid Deposit Amount!");
        }
    }

    public void withdraw(double amount) {
        if(amount > 0 && amount <= balance) {
            balance -= amount;
            JOptionPane.showMessageDialog(null, "✅ ₹" + amount + " Withdrawn Successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "❌ Insufficient Balance or Invalid Amount!");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class ModernBankApp extends JFrame implements ActionListener {
    
    BankAccount account = new BankAccount(1000);
    JTextField amountField;
    JButton checkBtn, depositBtn, withdrawBtn, exitBtn;
    JLabel title, subtitle;

    public ModernBankApp() {

        // Window Settings
        setTitle("🏦 Simple Banking System");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 247, 250));

        // Title
        title = new JLabel("Banking System", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBounds(100, 10, 250, 40);
        title.setForeground(new Color(0, 70, 140));
        add(title);

        subtitle = new JLabel("Manage your money securely", JLabel.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setBounds(100, 45, 250, 25);
        subtitle.setForeground(new Color(100, 100, 100));
        add(subtitle);

        // Input Field
        amountField = new JTextField();
        amountField.setBounds(110, 90, 220, 35);
        amountField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        amountField.setBorder(BorderFactory.createTitledBorder(" Amount (₹) "));
        add(amountField);

        // Buttons
        checkBtn = createButton("Check Balance", 50, 150);
        depositBtn = createButton("Deposit", 240, 150);
        withdrawBtn = createButton("Withdraw", 50, 210);
        exitBtn = createButton("Exit", 240, 210);

        add(checkBtn);
        add(depositBtn);
        add(withdrawBtn);
        add(exitBtn);

        setVisible(true);
    }

    private JButton createButton(String text, int x, int y) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 150, 45);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(new Color(0, 120, 215));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(this);
        return btn;
    }

    public void actionPerformed(ActionEvent e) {
        double amount = 0;

        if(!amountField.getText().trim().isEmpty()) {
            try {
                amount = Double.parseDouble(amountField.getText());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "⚠ Enter a valid number!");
                return;
            }
        }

        if(e.getSource() == checkBtn) {
            JOptionPane.showMessageDialog(null, "💰 Current Balance: ₹" + account.getBalance());
        } 
        else if(e.getSource() == depositBtn) {
            account.deposit(amount);
        }
        else if(e.getSource() == withdrawBtn) {
            account.withdraw(amount);
        }
        else if(e.getSource() == exitBtn) {
            JOptionPane.showMessageDialog(null, "👋 Thank you for Banking with Us!");
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new ModernBankApp();
    }
}
