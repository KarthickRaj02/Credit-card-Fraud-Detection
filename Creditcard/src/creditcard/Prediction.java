package creditcard;

import javax.swing.*;
import weka.classifiers.Classifier;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;

public class Prediction extends JFrame {

    Classifier svm, rf;
    Instances trainStructure;

    public Prediction(Classifier svm, Classifier rf, Instances trainStructure) {
        this.svm = svm;
        this.rf = rf;
        this.trainStructure = trainStructure;

        setTitle("Prediction");
        setSize(600, 500);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel label = new JLabel("Enter transaction 'amt' for prediction (example):");
        label.setBounds(50, 20, 400, 30);
        add(label);

        JTextField amtField = new JTextField();
        amtField.setBounds(50, 60, 200, 30);
        add(amtField);

        JButton predict = new JButton("Predict Fraud");
        predict.setBounds(50, 120, 200, 30);
        add(predict);

        predict.addActionListener(e -> {
            try {
                Instance inst = new DenseInstance(trainStructure.numAttributes());
                inst.setDataset(trainStructure);

                // For demo, only set "amt" column
                inst.setValue(4, Double.parseDouble(amtField.getText()));

                double svmPred = svm.classifyInstance(inst);
                double rfPred = rf.classifyInstance(inst);

                new Result(svmPred, rfPred).setVisible(true);
                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex);
            }
        });

        setVisible(true);
    }
}