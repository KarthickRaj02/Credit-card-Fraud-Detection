package creditcard;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.util.*;
import java.util.List;

public class Preprocessing extends JFrame {
    private List<String[]> data;  // Store data in a List of String arrays
    private JTable previewTable;
    private DefaultTableModel tableModel;
    private JLabel statsLabel;
    private JLabel originalRowsLabel;
    private JLabel cleanedRowsLabel;
    private int originalRowCount;
    private int cleanedRowCount;

    public Preprocessing(List<String[]> data) {
        this.data = data;
        this.originalRowCount = (data != null && !data.isEmpty()) ? data.size() - 1 : 0; // Exclude header
        this.cleanedRowCount = originalRowCount;

        // Frame settings
        setTitle("Data Preprocessing - Credit Card Fraud Detection");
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
        JLabel title = new JLabel("DATA PREPROCESSING MODULE");
        title.setBounds(250, 15, 400, 35);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        bg.add(title);
        
        // Subtitle
        JLabel subtitle = new JLabel("Clean, normalize and prepare data for analysis");
        subtitle.setBounds(280, 50, 400, 25);
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        bg.add(subtitle);

        // Stats Panel
        JPanel statsPanel = new JPanel();
        statsPanel.setBounds(50, 85, 800, 50);
        statsPanel.setBackground(new Color(0, 0, 0, 150));
        statsPanel.setLayout(new GridLayout(1, 3, 10, 10));
        statsPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
        bg.add(statsPanel);
        
        originalRowsLabel = new JLabel("Original Rows: " + originalRowCount, SwingConstants.CENTER);
        originalRowsLabel.setForeground(Color.WHITE);
        originalRowsLabel.setFont(new Font("Arial", Font.BOLD, 12));
        
        cleanedRowsLabel = new JLabel("Cleaned Rows: " + cleanedRowCount, SwingConstants.CENTER);
        cleanedRowsLabel.setForeground(new Color(0, 255, 100));
        cleanedRowsLabel.setFont(new Font("Arial", Font.BOLD, 12));
        
        statsLabel = new JLabel("Status: Data loaded", SwingConstants.CENTER);
        statsLabel.setForeground(Color.LIGHT_GRAY);
        statsLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        
        statsPanel.add(originalRowsLabel);
        statsPanel.add(cleanedRowsLabel);
        statsPanel.add(statsLabel);

        // Create buttons with styling
        JButton cleanBtn = createStyledButton("🧹 CLEAN DATA", 50, 150);
        JButton viewBtn = createStyledButton("👁️ VIEW CLEANED DATA", 250, 150);
        JButton missingBtn = createStyledButton("📊 HANDLE MISSING VALUES", 450, 150);
        JButton normalizeBtn = createStyledButton("📐 NORMALIZE DATA", 650, 150);
        JButton nextBtn = createStyledButton("➡️ NEXT", 650, 600);
        JButton backBtn = createStyledButton("⬅️ BACK", 50, 600);
        
        bg.add(cleanBtn);
        bg.add(viewBtn);
        bg.add(missingBtn);
        bg.add(normalizeBtn);
        bg.add(nextBtn);
        bg.add(backBtn);

        // Table setup for preview
        tableModel = new DefaultTableModel();
        previewTable = new JTable(tableModel);
        previewTable.setFont(new Font("Arial", Font.PLAIN, 11));
        previewTable.setRowHeight(25);
        previewTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        previewTable.getTableHeader().setBackground(new Color(0, 102, 204));
        previewTable.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane sp = new JScrollPane(previewTable);
        sp.setBounds(50, 200, 800, 380);
        sp.getViewport().setBackground(Color.WHITE);
        sp.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
        bg.add(sp);
        
        // Load initial data preview
        loadDataPreview();

        // Action listeners
        cleanBtn.addActionListener(e -> cleanData());
        viewBtn.addActionListener(e -> loadDataPreview());
        missingBtn.addActionListener(e -> handleMissingValues());
        normalizeBtn.addActionListener(e -> normalizeData());
        
        nextBtn.addActionListener(e -> {
            if (data == null || data.size() <= 1) {
                JOptionPane.showMessageDialog(this, "Please clean the data first!");
                return;
            }
            JOptionPane.showMessageDialog(this, "Data preprocessing completed!\nProceeding to data splitting...");
            new DataSplitting(data).setVisible(true);
            dispose();
        });
        
        backBtn.addActionListener(e -> {
            new DataCollection().setVisible(true);
            dispose();
        });

        setVisible(true);
    }
    
    private void loadDataPreview() {
        if (data == null || data.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No data to display!");
            return;
        }
        
        tableModel.setRowCount(0);
        
        // Set column headers from first row
        String[] headers = data.get(0);
        tableModel.setColumnIdentifiers(headers);
        
        // Add data rows (skip header)
        for (int i = 1; i < data.size(); i++) {
            tableModel.addRow(data.get(i));
        }
        
        statsLabel.setText("Status: Displaying " + (data.size() - 1) + " rows");
    }
    
    private void cleanData() {
        if (data == null || data.size() <= 1) {
            JOptionPane.showMessageDialog(this, "No data to clean!");
            return;
        }
        
        int beforeCount = data.size() - 1;
        
        // Remove rows with missing values (empty fields)
        List<String[]> cleanedData = new ArrayList<>();
        cleanedData.add(data.get(0)); // Add header
        
        for (int i = 1; i < data.size(); i++) {
            String[] row = data.get(i);
            boolean hasEmpty = false;
            
            for (String value : row) {
                if (value == null || value.trim().isEmpty() || value.trim().equals("NA") || value.trim().equals("NULL")) {
                    hasEmpty = true;
                    break;
                }
            }
            
            if (!hasEmpty) {
                cleanedData.add(row);
            }
        }
        
        int afterCount = cleanedData.size() - 1;
        int removedCount = beforeCount - afterCount;
        
        data = cleanedData;
        cleanedRowCount = afterCount;
        
        // Update stats
        cleanedRowsLabel.setText("Cleaned Rows: " + cleanedRowCount);
        cleanedRowsLabel.setForeground(new Color(0, 255, 100));
        statsLabel.setText("Status: Removed " + removedCount + " rows with missing values");
        
        loadDataPreview();
        
        JOptionPane.showMessageDialog(this, 
            "Data cleaned successfully!\n" +
            "Rows before: " + beforeCount + "\n" +
            "Rows after: " + afterCount + "\n" +
            "Removed: " + removedCount + " rows");
    }
    
    private void handleMissingValues() {
        if (data == null || data.size() <= 1) {
            JOptionPane.showMessageDialog(this, "No data to process!");
            return;
        }
        
        String[] options = {"Fill with Mean", "Fill with Median", "Fill with Zero", "Remove Rows"};
        int choice = JOptionPane.showOptionDialog(this, 
            "Choose how to handle missing values:", 
            "Handle Missing Values",
            JOptionPane.DEFAULT_OPTION, 
            JOptionPane.QUESTION_MESSAGE, 
            null, 
            options, 
            options[0]);
        
        int beforeCount = data.size() - 1;
        
        // Find numeric columns
        List<Integer> numericColumns = findNumericColumns();
        
        switch (choice) {
            case 0: // Fill with Mean
                fillMissingWithMean(numericColumns);
                break;
            case 1: // Fill with Median
                fillMissingWithMedian(numericColumns);
                break;
            case 2: // Fill with Zero
                fillMissingWithZero();
                break;
            case 3: // Remove Rows
                cleanData();
                return;
            default:
                return;
        }
        
        int afterCount = data.size() - 1;
        cleanedRowCount = afterCount;
        cleanedRowsLabel.setText("Cleaned Rows: " + cleanedRowCount);
        statsLabel.setText("Status: Handled missing values using " + options[choice]);
        
        loadDataPreview();
        JOptionPane.showMessageDialog(this, "Missing values handled successfully!");
    }
    
    private List<Integer> findNumericColumns() {
        List<Integer> numericCols = new ArrayList<>();
        if (data.size() > 1) {
            String[] firstRow = data.get(1);
            for (int i = 0; i < firstRow.length; i++) {
                try {
                    Double.parseDouble(firstRow[i]);
                    numericCols.add(i);
                } catch (NumberFormatException e) {
                    // Not numeric, skip
                }
            }
        }
        return numericCols;
    }
    
    private void fillMissingWithMean(List<Integer> numericColumns) {
        for (int col : numericColumns) {
            double sum = 0;
            int count = 0;
            
            // Calculate mean
            for (int i = 1; i < data.size(); i++) {
                String value = data.get(i)[col];
                if (value != null && !value.trim().isEmpty()) {
                    try {
                        sum += Double.parseDouble(value);
                        count++;
                    } catch (NumberFormatException e) {}
                }
            }
            
            final double mean = sum / count;
            
            // Fill missing values
            for (int i = 1; i < data.size(); i++) {
                String value = data.get(i)[col];
                if (value == null || value.trim().isEmpty()) {
                    data.get(i)[col] = String.valueOf(mean);
                }
            }
        }
    }
    
    private void fillMissingWithMedian(List<Integer> numericColumns) {
        for (int col : numericColumns) {
            List<Double> values = new ArrayList<>();
            
            // Collect numeric values
            for (int i = 1; i < data.size(); i++) {
                String value = data.get(i)[col];
                if (value != null && !value.trim().isEmpty()) {
                    try {
                        values.add(Double.parseDouble(value));
                    } catch (NumberFormatException e) {}
                }
            }
            
            Collections.sort(values);
            double median = values.get(values.size() / 2);
            
            // Fill missing values
            for (int i = 1; i < data.size(); i++) {
                String value = data.get(i)[col];
                if (value == null || value.trim().isEmpty()) {
                    data.get(i)[col] = String.valueOf(median);
                }
            }
        }
    }
    
    private void fillMissingWithZero() {
        for (int i = 1; i < data.size(); i++) {
            for (int j = 0; j < data.get(i).length; j++) {
                String value = data.get(i)[j];
                if (value == null || value.trim().isEmpty()) {
                    data.get(i)[j] = "0";
                }
            }
        }
    }
    
    private void normalizeData() {
        if (data == null || data.size() <= 1) {
            JOptionPane.showMessageDialog(this, "No data to normalize!");
            return;
        }
        
        List<Integer> numericColumns = findNumericColumns();
        
        for (int col : numericColumns) {
            double min = Double.MAX_VALUE;
            double max = Double.MIN_VALUE;
            
            // Find min and max
            for (int i = 1; i < data.size(); i++) {
                try {
                    double value = Double.parseDouble(data.get(i)[col]);
                    min = Math.min(min, value);
                    max = Math.max(max, value);
                } catch (NumberFormatException e) {}
            }
            
            // Normalize to [0,1] range
            for (int i = 1; i < data.size(); i++) {
                try {
                    double value = Double.parseDouble(data.get(i)[col]);
                    double normalized = (value - min) / (max - min);
                    data.get(i)[col] = String.format("%.6f", normalized);
                } catch (NumberFormatException e) {}
            }
        }
        
        statsLabel.setText("Status: Data normalized to [0,1] range");
        loadDataPreview();
        JOptionPane.showMessageDialog(this, "Data normalized successfully!\nAll numeric values scaled to [0,1] range.");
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

    public static void main(String[] args) {
        // Sample data for testing
        List<String[]> data = new ArrayList<>();
        data.add(new String[]{"ID", "Amount", "Transaction_Type", "is_fraud"});
        data.add(new String[]{"1", "100.0", "Online", "0"});
        data.add(new String[]{"2", "", "POS", "1"});  // Row with missing value
        data.add(new String[]{"3", "200.0", "Online", "0"});
        data.add(new String[]{"4", "50.0", "ATM", "1"});
        data.add(new String[]{"5", "null", "Online", "0"}); // Row with null
        
        SwingUtilities.invokeLater(() -> {
            new Preprocessing(data);
        });
    }
}