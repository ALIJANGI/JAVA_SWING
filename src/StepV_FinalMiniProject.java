/* یک پروژه ساده برای نشان دادن فاکتوریل و اعداد اول قبل عدد وارد شده بعد حذف آن */

import javax.swing.*;
import java.awt.*;

public class StepV_FinalMiniProject extends JFrame {

    private JTextField inputField;
    private JTextArea outputArea;

    public StepV_FinalMiniProject() {

        // -------- Frame settings --------
        setTitle("Smart Math Tool");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(new Color(240, 240, 240));

        // -------- Title --------
        JLabel title = new JLabel("Smart Math Tool", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setOpaque(true);
        title.setBackground(new Color(30, 30, 30));
        title.setForeground(Color.WHITE);
        title.setPreferredSize(new Dimension(100, 60));

        add(title, BorderLayout.NORTH);

        // -------- Input Panel --------
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        inputPanel.setBackground(Color.WHITE);

        JLabel inputLabel = new JLabel("Enter a number:");
        inputLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        inputField = new JTextField(10);
        inputField.setFont(new Font("Arial", Font.PLAIN, 16));

        inputPanel.add(inputLabel);
        inputPanel.add(inputField);

        add(inputPanel, BorderLayout.SOUTH);

        // -------- Center Panel --------
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(Color.WHITE);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        buttonPanel.setBackground(Color.WHITE);

        JButton primeBtn = new JButton("Show Primes");
        JButton factBtn = new JButton("Factorial");
        JButton clearBtn = new JButton("Clear");

        buttonPanel.add(primeBtn);
        buttonPanel.add(factBtn);
        buttonPanel.add(clearBtn);

        centerPanel.add(buttonPanel, BorderLayout.NORTH);

        // Output area
        outputArea = new JTextArea(10, 30);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(outputArea);

        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // -------- Actions --------
        primeBtn.addActionListener(e -> showPrimes());
        factBtn.addActionListener(e -> showFactorial());
        clearBtn.addActionListener(e -> clearAll());

        setVisible(true);
    }

    // -------- Logic Methods --------

    private void showPrimes() {
        int n = getInputNumber();
        if (n == -1) return;

        outputArea.setText("Prime numbers up to " + n + ":\n\n");

        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                outputArea.append(i + " ");
            }
        }
    }

    private void showFactorial() {
        int n = getInputNumber();
        if (n == -1) return;

        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        outputArea.setText("Factorial of " + n + ":\n\n" + fact);
    }

    private void clearAll() {
        inputField.setText("");
        outputArea.setText("");
        inputField.requestFocus();
    }

    private int getInputNumber() {
        String text = inputField.getText();

        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a number!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return -1;
        }

        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid number!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return -1;
        }
    }

    private boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    // -------- Main --------
    public static void main(String[] args) {
        new StepV_FinalMiniProject();
    }
}