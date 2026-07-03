package creditcard;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;

public class RegisterFrame extends JFrame {
    
    private JTextField fullnameField, usernameField, emailField, phoneField;
    private JPasswordField passwordField, confirmPasswordField;
    private UserDAO userDAO;
    
    public RegisterFrame() {
        setTitle("Register - Fraud Detection");
        setSize(550, 500);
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
        bg.setBounds(0, 0, 550, 500);
        bg.setLayout(null);
        add(bg);
        
        // Title
        JLabel title = new JLabel("CREATE NEW ACCOUNT");
        title.setBounds(150, 20, 250, 30);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        bg.add(title);
        
        // Full Name
        JLabel fullnameLabel = new JLabel("Full Name:");
        fullnameLabel.setBounds(100, 70, 100, 20);
        fullnameLabel.setForeground(Color.WHITE);
        bg.add(fullnameLabel);
        
        fullnameField = new JTextField();
        fullnameField.setBounds(200, 65, 250, 30);
        styleTextField(fullnameField);
        bg.add(fullnameField);
        
        // Username
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(100, 115, 100, 20);
        usernameLabel.setForeground(Color.WHITE);
        bg.add(usernameLabel);
        
        usernameField = new JTextField();
        usernameField.setBounds(200, 110, 250, 30);
        styleTextField(usernameField);
        bg.add(usernameField);
        
        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(100, 160, 100, 20);
        emailLabel.setForeground(Color.WHITE);
        bg.add(emailLabel);
        
        emailField = new JTextField();
        emailField.setBounds(200, 155, 250, 30);
        styleTextField(emailField);
        bg.add(emailField);
        
        // Phone
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(100, 205, 100, 20);
        phoneLabel.setForeground(Color.WHITE);
        bg.add(phoneLabel);
        
        phoneField = new JTextField();
        phoneField.setBounds(200, 200, 250, 30);
        styleTextField(phoneField);
        bg.add(phoneField);
        
        // Password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(100, 250, 100, 20);
        passwordLabel.setForeground(Color.WHITE);
        bg.add(passwordLabel);
        
        passwordField = new JPasswordField();
        passwordField.setBounds(200, 245, 250, 30);
        styleTextField(passwordField);
        bg.add(passwordField);
        
        // Confirm Password
        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setBounds(100, 295, 120, 20);
        confirmLabel.setForeground(Color.WHITE);
        bg.add(confirmLabel);
        
        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setBounds(200, 290, 250, 30);
        styleTextField(confirmPasswordField);
        bg.add(confirmPasswordField);
        
        // Register Button
        JButton registerBtn = new JButton("REGISTER");
        registerBtn.setBounds(175, 350, 200, 40);
        styleButton(registerBtn);
        bg.add(registerBtn);
        
        // Back to Login
        JLabel backLabel = new JLabel("Already have an account? Login here");
        backLabel.setBounds(150, 410, 250, 20);
        backLabel.setForeground(Color.LIGHT_GRAY);
        backLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        backLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bg.add(backLabel);
        
        // Register Button Action
        registerBtn.addActionListener(e -> {
            registerUser();
        });
        
        // Back Label Action
        backLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                new LoginFrame();
                dispose();
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                backLabel.setForeground(new Color(0, 150, 255));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                backLabel.setForeground(Color.LIGHT_GRAY);
            }
        });
        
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
    
    private void registerUser() {
        String fullname = fullnameField.getText().trim();
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        
        // Validation
        if (fullname.isEmpty() || username.isEmpty() || email.isEmpty() || 
            phone.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!");
            return;
        }
        
        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this, "Password must be at least 6 characters!");
            return;
        }
        
        // Check if username exists
        if (userDAO.isUsernameExists(username)) {
            JOptionPane.showMessageDialog(this, "Username already exists!");
            return;
        }
        
        // Check if email exists
        if (userDAO.isEmailExists(email)) {
            JOptionPane.showMessageDialog(this, "Email already registered!");
            return;
        }
        
        // Register user
        User newUser = new User(fullname, username, email, phone, password);
        
        if (userDAO.registerUser(newUser)) {
            JOptionPane.showMessageDialog(this, "Registration Successful!\nPlease login.");
            new LoginFrame();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Registration Failed!\nPlease try again.");
        }
    }
}