package creditcard;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;

public class PredictionResults extends JFrame {
    
    private int isFraud;
    private String transactionData;
    
    public PredictionResults(int isFraud, String transactionData) {
        this.isFraud = isFraud;
        this.transactionData = transactionData;
        
        setTitle("Prediction Results - Credit Card Fraud Detection");
        setSize(600, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Gradient Background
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
                g2d.fillOval(getWidth() - 100, getHeight() - 80, 150, 150);
                g2d.fillOval(-50, -50, 150, 150);
            }
        };
        bg.setBounds(0, 0, 600, 500);
        bg.setLayout(null);
        add(bg);
        
        // Result Panel
        JPanel resultPanel = new JPanel();
        resultPanel.setBounds(50, 50, 500, 300);
        resultPanel.setBackground(new Color(0, 0, 0, 150));
        resultPanel.setLayout(null);
        resultPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 2));
        bg.add(resultPanel);
        
        // Result Icon and Message
        JLabel resultIcon = new JLabel();
        JLabel resultMessage = new JLabel();
        
        if (isFraud == 1) {
            resultIcon.setText("⚠️");
            resultIcon.setFont(new Font("Arial", Font.BOLD, 60));
            resultIcon.setBounds(220, 30, 100, 70);
            resultIcon.setForeground(Color.RED);
            
            resultMessage.setText("FRAUD DETECTED!");
            resultMessage.setBounds(180, 110, 250, 40);
            resultMessage.setFont(new Font("Arial", Font.BOLD, 24));
            resultMessage.setForeground(Color.RED);
        } else {
            resultIcon.setText("✅");
            resultIcon.setFont(new Font("Arial", Font.BOLD, 60));
            resultIcon.setBounds(220, 30, 100, 70);
            resultIcon.setForeground(new Color(0, 255, 100));
            
            resultMessage.setText("LEGITIMATE TRANSACTION");
            resultMessage.setBounds(140, 110, 320, 40);
            resultMessage.setFont(new Font("Arial", Font.BOLD, 22));
            resultMessage.setForeground(new Color(0, 255, 100));
        }
        
        resultPanel.add(resultIcon);
        resultPanel.add(resultMessage);
        
        // Transaction Details
        JTextArea detailsArea = new JTextArea(transactionData);
        detailsArea.setEditable(false);
        detailsArea.setBackground(new Color(30, 30, 30));
        detailsArea.setForeground(Color.WHITE);
        detailsArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        JScrollPane scrollPane = new JScrollPane(detailsArea);
        scrollPane.setBounds(30, 170, 440, 100);
        resultPanel.add(scrollPane);
        
        // Finish Button
        JButton finishBtn = new JButton("FINISH");
        finishBtn.setBounds(200, 390, 200, 40);
        styleButton(finishBtn);
        bg.add(finishBtn);
        
        finishBtn.addActionListener(e -> {
            new IndexFrame();
            dispose();
        });
        
        setVisible(true);
    }
    
    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(0, 102, 204));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0, 82, 184));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0, 102, 204));
            }
        });
    }
}