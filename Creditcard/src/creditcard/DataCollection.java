package creditcard;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.io.*;
import java.util.*;  // This imports java.util.List
// Remove any import for java.awt.List

public class DataCollection extends JFrame {

    private File file;
    private JTable table;
    private DefaultTableModel tableModel;
    private java.util.List<String[]> data;  // Explicitly use java.util.List
    private JLabel fileNameLabel;
    private JLabel rowCountLabel;

    public DataCollection() {
        data = new ArrayList<>();  // This will now work correctly

        // Frame settings
        setTitle("Data Collection - Credit Card Fraud Detection");
        setSize(900, 650);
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
        bg.setBounds(0, 0, 900, 650);
        bg.setLayout(null);
        add(bg);

        // Title
        JLabel title = new JLabel("DATA COLLECTION MODULE");
        title.setBounds(300, 15, 400, 35);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        bg.add(title);
        
        // Subtitle
        JLabel subtitle = new JLabel("Upload CSV file containing transaction data");
        subtitle.setBounds(280, 50, 400, 25);
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        bg.add(subtitle);

        // Create buttons with styling
        JButton browseBtn = createStyledButton("📁 BROWSE CSV", 50, 100);
        JButton loadBtn = createStyledButton("🔄 LOAD DATA", 220, 100);
        JButton nextBtn = createStyledButton("➡️ NEXT", 650, 550);
        JButton backBtn = createStyledButton("⬅️ BACK", 50, 550);
        
        bg.add(browseBtn);
        bg.add(loadBtn);
        bg.add(nextBtn);
        bg.add(backBtn);
        
        // File info panel
        JPanel infoPanel = new JPanel();
        infoPanel.setBounds(390, 95, 450, 45);
        infoPanel.setBackground(new Color(0, 0, 0, 150));
        infoPanel.setLayout(null);
        infoPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
        bg.add(infoPanel);
        
        fileNameLabel = new JLabel("No file selected");
        fileNameLabel.setBounds(10, 5, 430, 18);
        fileNameLabel.setForeground(Color.LIGHT_GRAY);
        fileNameLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        infoPanel.add(fileNameLabel);
        
        rowCountLabel = new JLabel("Rows: 0 | Columns: 0");
        rowCountLabel.setBounds(10, 23, 430, 18);
        rowCountLabel.setForeground(Color.LIGHT_GRAY);
        rowCountLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        infoPanel.add(rowCountLabel);

        // JTable setup
        tableModel = new DefaultTableModel();
        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 11));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(0, 102, 204));
        table.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(50, 160, 800, 370);
        sp.getViewport().setBackground(Color.WHITE);
        sp.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
        bg.add(sp);

        // Browse CSV action
        browseBtn.addActionListener(e -> {
            JFileChooser jfc = new JFileChooser();
            jfc.setDialogTitle("Select CSV File");
            jfc.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("CSV Files", "csv"));
            
            if (jfc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                file = jfc.getSelectedFile();
                fileNameLabel.setText("Selected: " + file.getName());
                fileNameLabel.setForeground(new Color(0, 255, 100));
                JOptionPane.showMessageDialog(this, "File selected: " + file.getName());
            }
        });

        // Load CSV data into JTable and List
        loadBtn.addActionListener(e -> loadCSV());

        // Next → Move to preprocessing
        nextBtn.addActionListener(e -> {
            if (file == null) {
                JOptionPane.showMessageDialog(this, "Please select a CSV file first!");
                return;
            }
            if (data.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please load the data first!");
                return;
            }
            
            JOptionPane.showMessageDialog(this, "Data loaded successfully!\nTotal rows: " + data.size());
            new Preprocessing(data).setVisible(true);
            dispose();
        });
        
        // Back button action
        backBtn.addActionListener(e -> {
            new Dashboard(null).setVisible(true);
            dispose();
        });

        setVisible(true);
    }
    
    // Method to load the CSV data into List and JTable
    private void loadCSV() {
        if (file == null) {
            JOptionPane.showMessageDialog(this, "Please select a file first!");
            return;
        }

        // Clear existing data
        tableModel.setRowCount(0);
        data.clear();
        
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            String[] columns = null;
            int rowCount = 0;

            while ((line = br.readLine()) != null) {
                // Split the line by commas (handle quoted values)
                String[] row = parseCSVLine(line);
                
                if (columns == null) {
                    // Set column headers from the first row
                    columns = row;
                    tableModel.setColumnIdentifiers(columns);
                } else {
                    // Add data to the table model
                    if (row.length == columns.length) {
                        tableModel.addRow(row);
                        data.add(row);
                        rowCount++;
                    } else {
                        System.out.println("Skipping malformed row: " + Arrays.toString(row));
                    }
                }
            }
            
            // Update row count label
            rowCountLabel.setText("Rows: " + rowCount + " | Columns: " + columns.length);
            rowCountLabel.setForeground(new Color(0, 255, 100));
            
            JOptionPane.showMessageDialog(this, "Successfully loaded " + rowCount + " rows!");
            
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading file: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // Helper method to parse CSV lines (handles quoted values)
    private String[] parseCSVLine(String line) {
        java.util.List<String> values = new ArrayList<>();  // Explicitly use java.util.List
        boolean inQuotes = false;
        StringBuilder currentValue = new StringBuilder();
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                values.add(currentValue.toString().trim());
                currentValue = new StringBuilder();
            } else {
                currentValue.append(c);
            }
        }
        values.add(currentValue.toString().trim());
        
        return values.toArray(new String[0]);
    }
    
    // Method to create styled buttons
    private JButton createStyledButton(String text, int x, int y) {
        JButton button = new JButton(text);
        button.setBounds(x, y, 160, 40);
        button.setFont(new Font("Arial", Font.BOLD, 12));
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
    
    // Getter method for data (to be used by Preprocessing)
    public java.util.List<String[]> getData() {
        return data;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DataCollection();
        });
    }
}