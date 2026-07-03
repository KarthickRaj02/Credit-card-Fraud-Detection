package creditcard;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class IndexFrame extends JFrame {

    private Image backgroundImage;

    public IndexFrame() {
        setTitle("Credit Card Fraud Detection");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a gradient background image programmatically
        createGradientBackground();
        
        // Custom Background Panel
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };

        panel.setLayout(null);
        setContentPane(panel);

        // Create a semi-transparent panel for better text readability
        JPanel glassPanel = new JPanel();
        glassPanel.setLayout(null);
        glassPanel.setOpaque(false);
        glassPanel.setBounds(0, 0, 500, 350);
        panel.add(glassPanel);

        // Components
        JLabel title = new JLabel("CREDIT CARD FRAUD DETECTION");
        title.setBounds(60, 40, 400, 40);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitle = new JLabel("FRAUD DETECTION SYSTEM");
        subtitle.setBounds(80, 80, 350, 30);
        subtitle.setFont(new Font("Arial", Font.BOLD, 16));
        subtitle.setForeground(Color.WHITE);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel tech = new JLabel("Java Swing | Machine Learning | CSV Analysis");
        tech.setBounds(80, 120, 350, 25);
        tech.setFont(new Font("Arial", Font.PLAIN, 12));
        tech.setForeground(Color.LIGHT_GRAY);
        tech.setHorizontalAlignment(SwingConstants.CENTER);

        JButton login = new JButton("LOGIN");
        JButton register = new JButton("REGISTER");

        login.setBounds(180, 180, 140, 40);
        register.setBounds(180, 235, 140, 40);
        
        // Style buttons
        styleButton(login);
        styleButton(register);
        
        // ✅ ADD ACTION LISTENERS HERE - THIS IS WHAT YOU'RE MISSING
        login.addActionListener(e -> {
            // Open LoginFrame
            new LoginFrame();
            dispose(); // Optional: close IndexFrame
        });
        
        register.addActionListener(e -> {
            // Open RegisterFrame  
            new RegisterFrame();
            dispose(); // Optional: close IndexFrame
        });

        glassPanel.add(title);
        glassPanel.add(subtitle);
        glassPanel.add(tech);
        glassPanel.add(login);
        glassPanel.add(register);

        setVisible(true);
    }
    
    private void createGradientBackground() {
        BufferedImage img = new BufferedImage(500, 350, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = img.createGraphics();
        
        // Create gradient from dark blue to darker blue
        GradientPaint gradient = new GradientPaint(
            0, 0, new Color(25, 25, 112),      // Midnight Blue
            500, 350, new Color(0, 0, 0)        // Black
        );
        
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, 500, 350);
        
        // Add some decorative circles
        g2d.setColor(new Color(255, 255, 255, 30));
        g2d.fillOval(350, 250, 150, 150);
        g2d.fillOval(50, -50, 150, 150);
        
        g2d.dispose();
        backgroundImage = img;
    }
    
    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(0, 102, 204));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Add hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0, 82, 184));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0, 102, 204));
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new IndexFrame();
        });
    }
}