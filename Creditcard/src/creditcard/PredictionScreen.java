package creditcard;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import javax.swing.border.TitledBorder;

public class PredictionScreen extends JFrame {

    private JTextField stepField, typeField, amountField, nameOrigField, oldbalanceOrgField, newbalanceOrigField;
    private JTextField nameDestField, oldbalanceDestField, newbalanceDestField;
    private JComboBox<String> typeCombo;
    private JButton submitButton;
    private JButton backButton;

    public PredictionScreen() {
        // Frame settings
        setTitle("Transaction Prediction - Credit Card Fraud Detection");
        setSize(900, 700);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Gradient Background Panel
        JPanel bg = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(25, 25, 112),
                    getWidth(), getHeight(), new Color(0, 0, 0)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                g2d.setColor(new Color(255, 255, 255, 30));
                g2d.fillOval(getWidth() - 150, getHeight() - 100, 150, 150);
                g2d.fillOval(-50, -50, 150, 150);
            }
        };
        bg.setBounds(0, 0, 900, 700);
        bg.setLayout(null);
        add(bg);

        // Title
        JLabel title = new JLabel("TRANSACTION PREDICTION");
        title.setBounds(250, 15, 400, 35);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        bg.add(title);
        
        // Subtitle
        JLabel subtitle = new JLabel("Enter transaction details to check for fraudulent activity");
        subtitle.setBounds(250, 50, 450, 25);
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        bg.add(subtitle);

        // Input Panel
        JPanel inputPanel = new JPanel();
        inputPanel.setBounds(50, 90, 800, 480);
        inputPanel.setBackground(new Color(0, 0, 0, 100));
        inputPanel.setLayout(null);
        inputPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 102, 204), 2),
            "TRANSACTION DETAILS",
            TitledBorder.CENTER,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 14),
            Color.WHITE
        ));
        bg.add(inputPanel);

        // Row 1: Step
        JLabel stepLabel = createLabel("Step:", 50, 40);
        stepField = createTextField(200, 35, 180, 35);
        inputPanel.add(stepLabel);
        inputPanel.add(stepField);

        // Row 2: Transaction Type (with ComboBox)
        JLabel typeLabel = createLabel("Transaction Type:", 50, 90);
        String[] types = {"PAYMENT", "TRANSFER", "CASH_OUT", "DEBIT", "CASH_IN"};
        typeCombo = new JComboBox<>(types);
        typeCombo.setBounds(200, 85, 180, 35);
        typeCombo.setFont(new Font("Arial", Font.PLAIN, 12));
        typeCombo.setBackground(Color.WHITE);
        inputPanel.add(typeLabel);
        inputPanel.add(typeCombo);

        // Row 3: Amount
        JLabel amountLabel = createLabel("Amount:", 50, 140);
        amountField = createTextField(200, 135, 180, 35);
        inputPanel.add(amountLabel);
        inputPanel.add(amountField);

        // Separator Line
        JSeparator separator1 = new JSeparator();
        separator1.setBounds(50, 190, 700, 10);
        separator1.setForeground(new Color(0, 102, 204));
        inputPanel.add(separator1);

        // Section: Origin Account
        JLabel originTitle = new JLabel("━━━━━━━━━━━━━━━━━━━━ ORIGIN ACCOUNT ━━━━━━━━━━━━━━━━━━━━");
        originTitle.setBounds(50, 210, 700, 25);
        originTitle.setForeground(new Color(0, 255, 100));
        originTitle.setFont(new Font("Arial", Font.BOLD, 12));
        inputPanel.add(originTitle);

        // Name Orig
        JLabel nameOrigLabel = createLabel("Account Name:", 50, 250);
        nameOrigField = createTextField(200, 245, 250, 35);
        inputPanel.add(nameOrigLabel);
        inputPanel.add(nameOrigField);

        // Old Balance Orig
        JLabel oldbalanceOrgLabel = createLabel("Old Balance:", 50, 300);
        oldbalanceOrgField = createTextField(200, 295, 180, 35);
        inputPanel.add(oldbalanceOrgLabel);
        inputPanel.add(oldbalanceOrgField);

        // New Balance Orig
        JLabel newbalanceOrigLabel = createLabel("New Balance:", 450, 300);
        newbalanceOrigField = createTextField(600, 295, 180, 35);
        inputPanel.add(newbalanceOrigLabel);
        inputPanel.add(newbalanceOrigField);

        // Separator Line
        JSeparator separator2 = new JSeparator();
        separator2.setBounds(50, 350, 700, 10);
        separator2.setForeground(new Color(0, 102, 204));
        inputPanel.add(separator2);

        // Section: Destination Account
        JLabel destTitle = new JLabel("━━━━━━━━━━━━━━━━━━ DESTINATION ACCOUNT ━━━━━━━━━━━━━━━━━━");
        destTitle.setBounds(50, 370, 700, 25);
        destTitle.setForeground(new Color(255, 200, 0));
        destTitle.setFont(new Font("Arial", Font.BOLD, 12));
        inputPanel.add(destTitle);

        // Name Dest
        JLabel nameDestLabel = createLabel("Account Name:", 50, 410);
        nameDestField = createTextField(200, 405, 250, 35);
        inputPanel.add(nameDestLabel);
        inputPanel.add(nameDestField);

        // Old Balance Dest
        JLabel oldbalanceDestLabel = createLabel("Old Balance:", 50, 460);
        oldbalanceDestField = createTextField(200, 455, 180, 35);
        inputPanel.add(oldbalanceDestLabel);
        inputPanel.add(oldbalanceDestField);

        // New Balance Dest
        JLabel newbalanceDestLabel = createLabel("New Balance:", 450, 460);
        newbalanceDestField = createTextField(600, 455, 180, 35);
        inputPanel.add(newbalanceDestLabel);
        inputPanel.add(newbalanceDestField);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBounds(50, 590, 800, 60);
        buttonPanel.setBackground(new Color(0, 0, 0, 100));
        buttonPanel.setLayout(null);
        bg.add(buttonPanel);

        // Submit Button
        submitButton = createStyledButton("🔍 PREDICT FRAUD", 200, 12);
        buttonPanel.add(submitButton);
        
        // Back Button
        backButton = createStyledButton("⬅️ BACK TO DASHBOARD", 450, 12);
        buttonPanel.add(backButton);

        // Action listener for submit button
        submitButton.addActionListener(e -> {
            if (validateInputs()) {
                int isFraud = predictFraud();
                new PredictionResults(isFraud, getTransactionData()).setVisible(true);
                dispose();
            }
        });
        
        // Back button action
        backButton.addActionListener(e -> {
            new Dashboard(null).setVisible(true);
            dispose();
        });

        setVisible(true);
    }
    
    private JLabel createLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 150, 25);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        return label;
    }
    
    private JTextField createTextField(int x, int y, int width, int height) {
        JTextField field = new JTextField();
        field.setBounds(x, y, width, height);
        field.setFont(new Font("Arial", Font.PLAIN, 12));
        field.setBackground(new Color(255, 255, 255, 200));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 102, 204), 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        return field;
    }
    
    private boolean validateInputs() {
        if (stepField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Step!");
            return false;
        }
        if (amountField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Amount!");
            return false;
        }
        if (nameOrigField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Origin Account Name!");
            return false;
        }
        if (oldbalanceOrgField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Old Balance!");
            return false;
        }
        if (newbalanceOrigField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter New Balance!");
            return false;
        }
        if (nameDestField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Destination Account Name!");
            return false;
        }
        
        try {
            Integer.parseInt(stepField.getText().trim());
            Double.parseDouble(amountField.getText().trim());
            Double.parseDouble(oldbalanceOrgField.getText().trim());
            Double.parseDouble(newbalanceOrigField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values for Step, Amount, and Balance fields!");
            return false;
        }
        
        return true;
    }

    // Fraud prediction logic
    private int predictFraud() {
        try {
            double amount = Double.parseDouble(amountField.getText().trim());
            double oldBalance = Double.parseDouble(oldbalanceOrgField.getText().trim());
            double newBalance = Double.parseDouble(newbalanceOrigField.getText().trim());
            String type = (String) typeCombo.getSelectedItem();
            
            // Advanced fraud detection logic
            int fraudScore = 0;
            
            // Rule 1: High amount transactions
            if (amount > 10000) fraudScore += 30;
            else if (amount > 5000) fraudScore += 15;
            
            // Rule 2: Suspicious balance changes
            double balanceDiff = Math.abs(newBalance - oldBalance);
            if (balanceDiff > 5000 && amount > 1000) fraudScore += 25;
            
            // Rule 3: Transaction type
            if (type.equals("TRANSFER") && amount > 3000) fraudScore += 20;
            if (type.equals("CASH_OUT") && amount > 5000) fraudScore += 15;
            
            // Rule 4: Unusual balance pattern
            if (newBalance > oldBalance + amount * 0.5) fraudScore += 15;
            
            // Rule 5: Round number detection
            if (amount % 1000 == 0 && amount > 5000) fraudScore += 10;
            
            // Return fraud prediction (1 if fraud score >= 40)
            return fraudScore >= 40 ? 1 : 0;
            
        } catch (NumberFormatException ex) {
            return 0;
        }
    }
    
    private String getTransactionData() {
        StringBuilder data = new StringBuilder();
        data.append("Step: ").append(stepField.getText().trim()).append("\n");
        data.append("Type: ").append(typeCombo.getSelectedItem()).append("\n");
        data.append("Amount: $").append(amountField.getText().trim()).append("\n");
        data.append("Origin Account: ").append(nameOrigField.getText().trim()).append("\n");
        data.append("Old Balance: $").append(oldbalanceOrgField.getText().trim()).append("\n");
        data.append("New Balance: $").append(newbalanceOrigField.getText().trim()).append("\n");
        data.append("Destination Account: ").append(nameDestField.getText().trim()).append("\n");
        data.append("Dest Old Balance: $").append(oldbalanceDestField.getText().trim()).append("\n");
        data.append("Dest New Balance: $").append(newbalanceDestField.getText().trim()).append("\n");
        return data.toString();
    }
    
    private JButton createStyledButton(String text, int x, int y) {
        JButton button = new JButton(text);
        button.setBounds(x, y, 200, 40);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(new Color(0, 102, 204));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.WHITE, 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0, 82, 184));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0, 102, 204));
            }
        });
        
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PredictionScreen();
        });
    }
}