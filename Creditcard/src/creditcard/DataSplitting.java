package creditcard;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.util.*;
import java.util.List;
import javax.swing.border.TitledBorder;

public class DataSplitting extends JFrame {

    private List<String[]> data;
    private List<String[]> trainData;
    private List<String[]> testData;
    private JTable trainTable;
    private JTable testTable;
    private DefaultTableModel trainTableModel;
    private DefaultTableModel testTableModel;
    private JLabel trainSizeLabel;
    private JLabel testSizeLabel;
    private JLabel splitRatioLabel;
    private JComboBox<String> ratioCombo;
    private double trainRatio = 0.8;

    public DataSplitting(List<String[]> data) {
        this.data = data;
        this.trainData = new ArrayList<>();
        this.testData = new ArrayList<>();

        setTitle("Data Splitting - Credit Card Fraud Detection");
        setSize(1200, 700);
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
        bg.setBounds(0, 0, 1200, 700);
        bg.setLayout(null);
        add(bg);

        // Title
        JLabel title = new JLabel("DATA SPLITTING MODULE");
        title.setBounds(400, 15, 400, 35);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        bg.add(title);
        
        // Subtitle
        JLabel subtitle = new JLabel("Split data into Training and Testing sets for model evaluation");
        subtitle.setBounds(380, 50, 500, 25);
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        bg.add(subtitle);

        // Control Panel
        JPanel controlPanel = new JPanel();
        controlPanel.setBounds(50, 90, 1100, 60);
        controlPanel.setBackground(new Color(0, 0, 0, 150));
        controlPanel.setLayout(null);
        controlPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
        bg.add(controlPanel);
        
        JLabel ratioLabel = new JLabel("Split Ratio (Train/Test):");
        ratioLabel.setBounds(30, 20, 180, 25);
        ratioLabel.setForeground(Color.WHITE);
        ratioLabel.setFont(new Font("Arial", Font.BOLD, 12));
        controlPanel.add(ratioLabel);
        
        String[] ratios = {"60% / 40%", "70% / 30%", "80% / 20%", "90% / 10%"};
        ratioCombo = new JComboBox<>(ratios);
        ratioCombo.setBounds(220, 18, 150, 30);
        ratioCombo.setFont(new Font("Arial", Font.PLAIN, 12));
        ratioCombo.setBackground(Color.WHITE);
        ratioCombo.setSelectedIndex(2);
        controlPanel.add(ratioCombo);
        
        ratioCombo.addActionListener(e -> {
            String selected = (String) ratioCombo.getSelectedItem();
            if (selected.equals("60% / 40%")) trainRatio = 0.6;
            else if (selected.equals("70% / 30%")) trainRatio = 0.7;
            else if (selected.equals("80% / 20%")) trainRatio = 0.8;
            else if (selected.equals("90% / 10%")) trainRatio = 0.9;
            splitRatioLabel.setText("Train: " + (int)(trainRatio * 100) + "% | Test: " + (int)((1-trainRatio) * 100) + "%");
        });
        
        splitRatioLabel = new JLabel("Train: 80% | Test: 20%");
        splitRatioLabel.setBounds(400, 20, 180, 25);
        splitRatioLabel.setForeground(new Color(0, 255, 100));
        splitRatioLabel.setFont(new Font("Arial", Font.BOLD, 12));
        controlPanel.add(splitRatioLabel);
        
        JButton splitBtn = createStyledButton("SPLIT DATA", 600, 12);
        controlPanel.add(splitBtn);
        
        trainSizeLabel = new JLabel("Training Set: 0 rows");
        trainSizeLabel.setBounds(820, 10, 250, 20);
        trainSizeLabel.setForeground(new Color(0, 255, 100));
        trainSizeLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        controlPanel.add(trainSizeLabel);
        
        testSizeLabel = new JLabel("Testing Set: 0 rows");
        testSizeLabel.setBounds(820, 35, 250, 20);
        testSizeLabel.setForeground(new Color(255, 200, 0));
        testSizeLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        controlPanel.add(testSizeLabel);
        
        // Training Set Panel
        JPanel trainPanel = new JPanel();
        trainPanel.setBounds(50, 170, 530, 400);
        trainPanel.setBackground(new Color(0, 0, 0, 100));
        trainPanel.setLayout(null);
        trainPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 255, 100), 2),
            "TRAINING SET",
            TitledBorder.CENTER,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 14),
            new Color(0, 255, 100)
        ));
        bg.add(trainPanel);
        
        trainTableModel = new DefaultTableModel();
        trainTable = new JTable(trainTableModel);
        trainTable.setFont(new Font("Arial", Font.PLAIN, 10));
        trainTable.setRowHeight(22);
        trainTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 11));
        trainTable.getTableHeader().setBackground(new Color(0, 102, 204));
        trainTable.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane trainSP = new JScrollPane(trainTable);
        trainSP.setBounds(10, 25, 510, 365);
        trainSP.getViewport().setBackground(Color.WHITE);
        trainSP.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
        trainPanel.add(trainSP);
        
        // Testing Set Panel
        JPanel testPanel = new JPanel();
        testPanel.setBounds(620, 170, 530, 400);
        testPanel.setBackground(new Color(0, 0, 0, 100));
        testPanel.setLayout(null);
        testPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(255, 100, 100), 2),
            "TESTING SET",
            TitledBorder.CENTER,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 14),
            new Color(255, 100, 100)
        ));
        bg.add(testPanel);
        
        testTableModel = new DefaultTableModel();
        testTable = new JTable(testTableModel);
        testTable.setFont(new Font("Arial", Font.PLAIN, 10));
        testTable.setRowHeight(22);
        testTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 11));
        testTable.getTableHeader().setBackground(new Color(0, 102, 204));
        testTable.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane testSP = new JScrollPane(testTable);
        testSP.setBounds(10, 25, 510, 365);
        testSP.getViewport().setBackground(Color.WHITE);
        testSP.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
        testPanel.add(testSP);
        
        // Navigation Buttons
        JButton backBtn = createStyledButton("BACK", 50, 600);
        JButton nextBtn = createStyledButton("NEXT TO CLASSIFICATION", 850, 600);
        
        bg.add(backBtn);
        bg.add(nextBtn);
        
        splitBtn.addActionListener(e -> performDataSplit());
        
        backBtn.addActionListener(e -> {
            new Preprocessing(data).setVisible(true);
            dispose();
        });
        
        nextBtn.addActionListener(e -> {
            if (trainData.isEmpty() || testData.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please split the data first!");
                return;
            }
            JOptionPane.showMessageDialog(this, 
                "Data splitting completed!\n\n" +
                "Training Set: " + (trainData.size() - 1) + " rows\n" +
                "Testing Set: " + (testData.size() - 1) + " rows\n\n" +
                "Proceeding to Classification...");
            new Classification(trainData, testData).setVisible(true);
            dispose();
        });
        
        setVisible(true);
    }
    
    private void performDataSplit() {
        if (data == null || data.size() <= 1) {
            JOptionPane.showMessageDialog(this, "No data to split!");
            return;
        }
        
        trainData.clear();
        testData.clear();
        
        trainData.add(data.get(0));
        testData.add(data.get(0));
        
        List<String[]> dataRows = new ArrayList<>(data.subList(1, data.size()));
        Collections.shuffle(dataRows, new Random(42));
        
        int trainSize = (int) (dataRows.size() * trainRatio);
        
        for (int i = 0; i < dataRows.size(); i++) {
            if (i < trainSize) {
                trainData.add(dataRows.get(i));
            } else {
                testData.add(dataRows.get(i));
            }
        }
        
        trainSizeLabel.setText("Training Set: " + (trainData.size() - 1) + " rows (" + (int)(trainRatio * 100) + "%)");
        testSizeLabel.setText("Testing Set: " + (testData.size() - 1) + " rows (" + (int)((1-trainRatio) * 100) + "%)");
        
        displayData(trainTableModel, trainData);
        displayData(testTableModel, testData);
        
        JOptionPane.showMessageDialog(this, 
            "Data split completed successfully!\n\n" +
            "Training Set: " + (trainData.size() - 1) + " rows (" + (int)(trainRatio * 100) + "%)\n" +
            "Testing Set: " + (testData.size() - 1) + " rows (" + (int)((1-trainRatio) * 100) + "%)");
    }
    
    private void displayData(DefaultTableModel model, List<String[]> dataset) {
        model.setRowCount(0);
        
        if (dataset.isEmpty()) return;
        
        model.setColumnIdentifiers(dataset.get(0));
        
        for (int i = 1; i < dataset.size(); i++) {
            model.addRow(dataset.get(i));
        }
    }
    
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
        List<String[]> data = new ArrayList<>();
        data.add(new String[]{"ID", "Amount", "Transaction_Type", "Location", "is_fraud"});
        data.add(new String[]{"1", "100.0", "Online", "USA", "0"});
        data.add(new String[]{"2", "150.0", "POS", "UK", "1"});
        data.add(new String[]{"3", "200.0", "Online", "Canada", "0"});
        data.add(new String[]{"4", "50.0", "ATM", "India", "1"});
        data.add(new String[]{"5", "300.0", "Online", "USA", "0"});
        
        SwingUtilities.invokeLater(() -> {
            new DataSplitting(data);
        });
    }
}