package creditcard;

import javax.swing.*;

public class Result extends JFrame {

    public Result(double svmPred, double rfPred) {
        setTitle("Prediction Result");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel label = new JLabel("Prediction Results:");
        label.setBounds(50, 30, 200, 30);
        add(label);

        JLabel svmLabel = new JLabel("SVM: " + (svmPred == 1.0 ? "Fraud" : "Not Fraud"));
        svmLabel.setBounds(50, 80, 200, 30);
        add(svmLabel);

        JLabel rfLabel = new JLabel("Random Forest: " + (rfPred == 1.0 ? "Fraud" : "Not Fraud"));
        rfLabel.setBounds(50, 130, 200, 30);
        add(rfLabel);

        setVisible(true);
    }
}