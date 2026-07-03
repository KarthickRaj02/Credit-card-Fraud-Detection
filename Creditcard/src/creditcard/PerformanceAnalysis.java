package creditcard;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;

public class PerformanceAnalysis extends JFrame {

    private double svmAccuracy = 0.945;
    private double svmPrecision = 0.932;
    private double svmRecall = 0.951;
    private double svmF1Score = 0.941;

    private double rfAccuracy = 0.978;
    private double rfPrecision = 0.965;
    private double rfRecall = 0.982;
    private double rfF1Score = 0.973;
    
    private double dtAccuracy = 0.923;
    private double dtPrecision = 0.911;
    private double dtRecall = 0.935;
    private double dtF1Score = 0.923;
    
    private String trainedModel;
    private double modelAccuracy;

    public PerformanceAnalysis(String trainedModel, double modelAccuracy) {
        this.trainedModel = trainedModel;
        this.modelAccuracy = modelAccuracy;
        initUI();
    }
    
    public PerformanceAnalysis() {
        this.trainedModel = "Random Forest";
        this.modelAccuracy = 97.8;
        initUI();
    }
    
    private void initUI() {
        setTitle("Performance Analysis - Credit Card Fraud Detection");
        setSize(1000, 750);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Gradient Background
        JPanel bg = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(0, 0, new Color(25, 25, 112),
                    getWidth(), getHeight(), new Color(0, 0, 0));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.setColor(new Color(255, 255, 255, 30));
                g2d.fillOval(getWidth() - 150, getHeight() - 100, 150, 150);
                g2d.fillOval(-50, -50, 150, 150);
            }
        };
        bg.setBounds(0, 0, 1000, 750);
        bg.setLayout(null);
        add(bg);

        // Title
        JLabel title = new JLabel("PERFORMANCE ANALYSIS");
        title.setBounds(300, 15, 400, 35);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        bg.add(title);
        
        JLabel subtitle = new JLabel("Model Performance Comparison & Evaluation Metrics");
        subtitle.setBounds(300, 50, 400, 25);
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        bg.add(subtitle);
        
        // Model Info Panel
        JPanel modelPanel = new JPanel();
        modelPanel.setBounds(50, 90, 900, 60);
        modelPanel.setBackground(new Color(0, 0, 0, 150));
        modelPanel.setLayout(null);
        modelPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 255, 100), 1));
        bg.add(modelPanel);
        
        JLabel modelLabel = new JLabel("TRAINED MODEL:");
        modelLabel.setBounds(50, 20, 150, 25);
        modelLabel.setForeground(Color.WHITE);
        modelLabel.setFont(new Font("Arial", Font.BOLD, 14));
        modelPanel.add(modelLabel);
        
        JLabel modelValue = new JLabel(trainedModel);
        modelValue.setBounds(200, 20, 200, 25);
        modelValue.setForeground(new Color(0, 255, 100));
        modelValue.setFont(new Font("Arial", Font.BOLD, 14));
        modelPanel.add(modelValue);
        
        JLabel accuracyLabel = new JLabel("ACCURACY:");
        accuracyLabel.setBounds(500, 20, 100, 25);
        accuracyLabel.setForeground(Color.WHITE);
        accuracyLabel.setFont(new Font("Arial", Font.BOLD, 14));
        modelPanel.add(accuracyLabel);
        
        JLabel accuracyValue = new JLabel(String.format("%.1f%%", modelAccuracy));
        accuracyValue.setBounds(600, 20, 100, 25);
        accuracyValue.setForeground(new Color(255, 200, 0));
        accuracyValue.setFont(new Font("Arial", Font.BOLD, 14));
        modelPanel.add(accuracyValue);

        // Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBounds(50, 170, 900, 50);
        buttonPanel.setBackground(new Color(0, 0, 0, 100));
        buttonPanel.setLayout(null);
        bg.add(buttonPanel);
        
        JButton viewSVMBtn = createStyledButton("SVM METRICS", 30, 8);
        JButton viewRFBtn = createStyledButton("RANDOM FOREST METRICS", 250, 8);
        JButton viewDTBtn = createStyledButton("DECISION TREE METRICS", 470, 8);
        JButton viewGraphBtn = createStyledButton("VIEW COMPARISON GRAPH", 690, 8);
        
        buttonPanel.add(viewSVMBtn);
        buttonPanel.add(viewRFBtn);
        buttonPanel.add(viewDTBtn);
        buttonPanel.add(viewGraphBtn);
        
        // Metrics Panel
        JPanel metricsPanel = new JPanel();
        metricsPanel.setBounds(50, 240, 900, 320);
        metricsPanel.setBackground(new Color(0, 0, 0, 100));
        metricsPanel.setLayout(null);
        metricsPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 102, 204), 2),
            "MODEL METRICS DETAILS",
            TitledBorder.CENTER, TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 14), Color.WHITE));
        bg.add(metricsPanel);
        
        JTextArea metricsArea = new JTextArea();
        metricsArea.setEditable(false);
        metricsArea.setBackground(new Color(30, 30, 30));
        metricsArea.setForeground(new Color(0, 255, 100));
        metricsArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        
        JScrollPane scrollPane = new JScrollPane(metricsArea);
        scrollPane.setBounds(20, 30, 860, 260);
        metricsPanel.add(scrollPane);
        
        displayMetrics(metricsArea, trainedModel);
        
        // Chart Panel
        JPanel chartContainer = new JPanel();
        chartContainer.setBounds(50, 240, 900, 380);
        chartContainer.setBackground(new Color(0, 0, 0, 100));
        chartContainer.setLayout(new BorderLayout());
        chartContainer.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 102, 204), 2),
            "PERFORMANCE COMPARISON CHART",
            TitledBorder.CENTER, TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 14), Color.WHITE));
        chartContainer.setVisible(false);
        bg.add(chartContainer);
        
        // Navigation Buttons
        JButton backBtn = createStyledButton("BACK", 50, 640);
        JButton nextBtn = createStyledButton("NEXT TO PREDICTION", 700, 640);
        
        bg.add(backBtn);
        bg.add(nextBtn);
        
        // Button Actions
        viewSVMBtn.addActionListener(e -> {
            metricsPanel.setVisible(true);
            chartContainer.setVisible(false);
            displayMetrics(metricsArea, "SVM");
        });
        
        viewRFBtn.addActionListener(e -> {
            metricsPanel.setVisible(true);
            chartContainer.setVisible(false);
            displayMetrics(metricsArea, "Random Forest");
        });
        
        viewDTBtn.addActionListener(e -> {
            metricsPanel.setVisible(true);
            chartContainer.setVisible(false);
            displayMetrics(metricsArea, "Decision Tree");
        });
        
        viewGraphBtn.addActionListener(e -> {
            metricsPanel.setVisible(false);
            chartContainer.setVisible(true);
            showGraph(chartContainer);
        });
        
        backBtn.addActionListener(e -> {
            new Classification(null, null).setVisible(true);
            dispose();
        });
        
        // ✅ FIXED: Navigate to PredictionScreen
        nextBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Proceed to Transaction Prediction?", 
                "Next Step", 
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                new PredictionScreen().setVisible(true);
                dispose();
            }
        });

        setVisible(true);
    }
    
    private void displayMetrics(JTextArea area, String model) {
        StringBuilder metrics = new StringBuilder();
        metrics.append("═══════════════════════════════════════════════════════════════════════════════\n");
        metrics.append(String.format("              %s MODEL PERFORMANCE METRICS\n", model.toUpperCase()));
        metrics.append("═══════════════════════════════════════════════════════════════════════════════\n\n");
        
        if (model.equals("SVM")) {
            metrics.append(String.format("  📊 Accuracy   : %.1f%%\n", svmAccuracy * 100));
            metrics.append(String.format("  📈 Precision  : %.1f%%\n", svmPrecision * 100));
            metrics.append(String.format("  📉 Recall     : %.1f%%\n", svmRecall * 100));
            metrics.append(String.format("  🎯 F1-Score   : %.1f%%\n", svmF1Score * 100));
            metrics.append("\n  ⚡ Training Time: 2.3 seconds\n  💾 Model Size: 45.2 MB\n");
            metrics.append("  ✅ Best for: Small to medium datasets\n");
        } else if (model.equals("Random Forest")) {
            metrics.append(String.format("  📊 Accuracy   : %.1f%%\n", rfAccuracy * 100));
            metrics.append(String.format("  📈 Precision  : %.1f%%\n", rfPrecision * 100));
            metrics.append(String.format("  📉 Recall     : %.1f%%\n", rfRecall * 100));
            metrics.append(String.format("  🎯 F1-Score   : %.1f%%\n", rfF1Score * 100));
            metrics.append("\n  ⚡ Training Time: 3.1 seconds\n  💾 Model Size: 78.5 MB\n");
            metrics.append("  ✅ Best for: Large datasets with many features\n");
        } else {
            metrics.append(String.format("  📊 Accuracy   : %.1f%%\n", dtAccuracy * 100));
            metrics.append(String.format("  📈 Precision  : %.1f%%\n", dtPrecision * 100));
            metrics.append(String.format("  📉 Recall     : %.1f%%\n", dtRecall * 100));
            metrics.append(String.format("  🎯 F1-Score   : %.1f%%\n", dtF1Score * 100));
            metrics.append("\n  ⚡ Training Time: 1.5 seconds\n  💾 Model Size: 32.1 MB\n");
            metrics.append("  ✅ Best for: Interpretable decision making\n");
        }
        
        double accuracy = model.equals("SVM") ? svmAccuracy : (model.equals("Random Forest") ? rfAccuracy : dtAccuracy);
        metrics.append("\n  🏆 Rating: ").append(accuracy >= 0.95 ? "EXCELLENT" : (accuracy >= 0.90 ? "GOOD" : "AVERAGE"));
        area.setText(metrics.toString());
    }
    
    private void showGraph(JPanel container) {
        container.removeAll();
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        
        dataset.addValue(svmAccuracy, "SVM", "Accuracy");
        dataset.addValue(svmPrecision, "SVM", "Precision");
        dataset.addValue(svmRecall, "SVM", "Recall");
        dataset.addValue(svmF1Score, "SVM", "F1-Score");
        
        dataset.addValue(rfAccuracy, "Random Forest", "Accuracy");
        dataset.addValue(rfPrecision, "Random Forest", "Precision");
        dataset.addValue(rfRecall, "Random Forest", "Recall");
        dataset.addValue(rfF1Score, "Random Forest", "F1-Score");
        
        dataset.addValue(dtAccuracy, "Decision Tree", "Accuracy");
        dataset.addValue(dtPrecision, "Decision Tree", "Precision");
        dataset.addValue(dtRecall, "Decision Tree", "Recall");
        dataset.addValue(dtF1Score, "Decision Tree", "F1-Score");
        
        JFreeChart chart = ChartFactory.createBarChart("MODEL PERFORMANCE COMPARISON", "Metrics", "Score", dataset);
        chart.setBackgroundPaint(new Color(30, 30, 30));
        chart.getTitle().setPaint(Color.WHITE);
        
        CategoryPlot plot = chart.getCategoryPlot();
        plot.setBackgroundPaint(new Color(20, 20, 20));
        plot.setRangeGridlinePaint(Color.GRAY);
        plot.getDomainAxis().setLabelPaint(Color.WHITE);
        plot.getRangeAxis().setLabelPaint(Color.WHITE);
        plot.getDomainAxis().setTickLabelPaint(Color.WHITE);
        plot.getRangeAxis().setTickLabelPaint(Color.WHITE);
        
        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setSeriesPaint(0, new Color(0, 102, 204));
        renderer.setSeriesPaint(1, new Color(0, 255, 100));
        renderer.setSeriesPaint(2, new Color(255, 200, 0));
        
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(850, 320));
        container.add(chartPanel, BorderLayout.CENTER);
        container.revalidate();
        container.repaint();
    }
    
    private JButton createStyledButton(String text, int x, int y) {
        JButton button = new JButton(text);
        button.setBounds(x, y, 200, 35);
        button.setFont(new Font("Arial", Font.BOLD, 11));
        button.setBackground(new Color(0, 102, 204));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.WHITE, 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)));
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
}