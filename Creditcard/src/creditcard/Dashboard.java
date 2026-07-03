package creditcard;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;

public class Dashboard extends JFrame {
    
    private User currentUser;

    // Constructor with User parameter (called after login)
    public Dashboard(User user) {
        this.currentUser = user;
        
        setTitle("Dashboard - Credit Card Fraud Detection");
        setSize(800, 550);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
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
        bg.setBounds(0, 0, 800, 550);
        bg.setLayout(null);
        add(bg);
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBounds(0, 0, 800, 80);
        headerPanel.setBackground(new Color(0, 0, 0, 100));
        headerPanel.setLayout(null);
        bg.add(headerPanel);
        
        // Title
        JLabel title = new JLabel("CREDIT CARD FRAUD DETECTION SYSTEM");
        title.setBounds(200, 15, 450, 30);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(title);
        
        // Welcome message
        JLabel welcomeLabel = new JLabel("Welcome, " + (user != null ? user.getFullname() : "User") + "!");
        welcomeLabel.setBounds(50, 45, 300, 25);
        welcomeLabel.setForeground(Color.LIGHT_GRAY);
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        headerPanel.add(welcomeLabel);
        
        // Logout Button
        JButton logoutBtn = new JButton("LOGOUT");
        logoutBtn.setBounds(680, 20, 90, 35);
        styleButton(logoutBtn);
        headerPanel.add(logoutBtn);
        
        logoutBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout", 
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                new IndexFrame();
                dispose();
            }
        });
        
        // Main Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBounds(50, 100, 700, 400);
        contentPanel.setBackground(new Color(0, 0, 0, 100));
        contentPanel.setLayout(null);
        contentPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
        bg.add(contentPanel);
        
        // Section Title
        JLabel sectionTitle = new JLabel("FRAUD DETECTION WORKFLOW");
        sectionTitle.setBounds(250, 15, 300, 30);
        sectionTitle.setForeground(Color.WHITE);
        sectionTitle.setFont(new Font("Arial", Font.BOLD, 16));
        sectionTitle.setHorizontalAlignment(SwingConstants.CENTER);
        contentPanel.add(sectionTitle);
        
        // Create buttons with proper bounds
        JButton b1 = createStyledButton("DATA COLLECTION", 100, 70);
        JButton b2 = createStyledButton("PREPROCESSING", 380, 70);
        JButton b3 = createStyledButton("DATA SPLITTING", 100, 140);
        JButton b4 = createStyledButton("CLASSIFICATION", 380, 140);
        JButton b5 = createStyledButton("PREDICTION", 240, 210);
        
        contentPanel.add(b1);
        contentPanel.add(b2);
        contentPanel.add(b3);
        contentPanel.add(b4);
        contentPanel.add(b5);
        
        // User Info Panel (bottom of content panel)
        if (user != null) {
            JPanel infoPanel = new JPanel();
            infoPanel.setBounds(50, 280, 600, 100);
            infoPanel.setBackground(new Color(0, 0, 0, 80));
            infoPanel.setLayout(new GridLayout(2, 2, 10, 10));
            infoPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
            contentPanel.add(infoPanel);
            
            JLabel usernameInfo = new JLabel("Username: " + user.getUsername());
            usernameInfo.setForeground(Color.WHITE);
            usernameInfo.setFont(new Font("Arial", Font.PLAIN, 12));
            usernameInfo.setHorizontalAlignment(SwingConstants.CENTER);
            
            JLabel emailInfo = new JLabel("Email: " + user.getEmail());
            emailInfo.setForeground(Color.WHITE);
            emailInfo.setFont(new Font("Arial", Font.PLAIN, 12));
            emailInfo.setHorizontalAlignment(SwingConstants.CENTER);
            
            JLabel phoneInfo = new JLabel("Phone: " + user.getPhone());
            phoneInfo.setForeground(Color.WHITE);
            phoneInfo.setFont(new Font("Arial", Font.PLAIN, 12));
            phoneInfo.setHorizontalAlignment(SwingConstants.CENTER);
            
            JLabel memberInfo = new JLabel("Member since: " + (user.getCreatedAt() != null ? user.getCreatedAt().substring(0, 10) : "New"));
            memberInfo.setForeground(Color.WHITE);
            memberInfo.setFont(new Font("Arial", Font.PLAIN, 12));
            memberInfo.setHorizontalAlignment(SwingConstants.CENTER);
            
            infoPanel.add(usernameInfo);
            infoPanel.add(emailInfo);
            infoPanel.add(phoneInfo);
            infoPanel.add(memberInfo);
        }
        
        // Button Actions
        b1.addActionListener(e -> {
            new DataCollection();
            dispose();
        });
        
        b2.addActionListener(e -> {
            // For now, create sample data or pass actual data
            if (DataCollection.data != null) {
                new Preprocessing(DataCollection.data);
            } else {
                JOptionPane.showMessageDialog(this, "Please load data first in Data Collection!");
            }
            dispose();
        });
        
        b3.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Data Splitting Module\nSplitting data into train/test sets...");
            // new DataSplitting(data).setVisible(true);
        });
        
        b4.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Classification Module\nApplying ML algorithms...");
        });
        
        b5.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Prediction Module\nAnalyzing transactions for fraud...");
        });
        
        setVisible(true);
    }
    
    // Helper method to create styled buttons
    private JButton createStyledButton(String text, int x, int y) {
        JButton button = new JButton(text);
        button.setBounds(x, y, 220, 45);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(new Color(0, 102, 204));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.WHITE, 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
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
    
    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBackground(new Color(200, 50, 50));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(180, 40, 40));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(200, 50, 50));
            }
        });
    }
    
    // Default constructor (for testing without login)
    public Dashboard() {
        this(null);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Dashboard();
        });
    }
}