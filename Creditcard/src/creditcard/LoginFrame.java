package creditcard;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.net.InetAddress;

public class LoginFrame extends JFrame {
    
    private JTextField usernameField;
    private JPasswordField passwordField;
    private UserDAO userDAO;
    
    public LoginFrame() {
        setTitle("Login - Fraud Detection");
        setSize(500, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        userDAO = new UserDAO();
        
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
        bg.setBounds(0, 0, 500, 400);
        bg.setLayout(null);
        add(bg);
        
        // Title
        JLabel title = new JLabel("CREDIT CARD FRAUD DETECTION");
        title.setBounds(60, 20, 400, 40);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        bg.add(title);
        
        JLabel subtitle = new JLabel("LOGIN TO YOUR ACCOUNT");
        subtitle.setBounds(150, 55, 200, 25);
        subtitle.setFont(new Font("Arial", Font.BOLD, 12));
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        bg.add(subtitle);
        
        // Username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(100, 110, 80, 20);
        userLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        userLabel.setForeground(Color.WHITE);
        bg.add(userLabel);
        
        usernameField = new JTextField();
        usernameField.setBounds(180, 105, 200, 30);
        styleTextField(usernameField);
        bg.add(usernameField);
        
        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(100, 160, 80, 20);
        passLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        passLabel.setForeground(Color.WHITE);
        bg.add(passLabel);
        
        passwordField = new JPasswordField();
        passwordField.setBounds(180, 155, 200, 30);
        styleTextField(passwordField);
        bg.add(passwordField);
        
        // Login Button
        JButton loginBtn = new JButton("LOGIN");
        loginBtn.setBounds(180, 220, 200, 40);
        styleButton(loginBtn);
        bg.add(loginBtn);
        
        // Register Link
        JLabel registerLabel = new JLabel("Don't have an account? Register here");
        registerLabel.setBounds(140, 280, 220, 20);
        registerLabel.setForeground(Color.LIGHT_GRAY);
        registerLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        registerLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bg.add(registerLabel);
        
        // Login Action
        loginBtn.addActionListener(e -> {
            performLogin();
        });
        
        // Register Link Action
        registerLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                new RegisterFrame();
                dispose();
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                registerLabel.setForeground(new Color(0, 150, 255));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                registerLabel.setForeground(Color.LIGHT_GRAY);
            }
        });
        
        // Enter key to login
        getRootPane().setDefaultButton(loginBtn);
        
        setVisible(true);
    }
    
    private void styleTextField(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 12));
        field.setBackground(new Color(255, 255, 255, 200));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 102, 204), 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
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
    
    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter username and password!");
            return;
        }
        
        // Authenticate user
        User user = userDAO.loginUser(username, password);
        
        if (user != null) {
            try {
                // Save login history
                String ipAddress = InetAddress.getLocalHost().getHostAddress();
                userDAO.saveLoginHistory(user.getId(), ipAddress, "SUCCESS");
                
                JOptionPane.showMessageDialog(this, "Login Successful!\nWelcome " + user.getFullname());
                new Dashboard(user);
                dispose();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password!");
        }
    }
}