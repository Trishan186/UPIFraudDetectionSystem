package com.upi.gui;
import javax.swing.*;
import com.upi.model.Transaction;
import com.upi.model.TransactionStore;

public class Dashboard extends JFrame {

    public Dashboard() {

        setTitle("UPI Fraud Detection Dashboard");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("UPI Fraud Detection Dashboard");
        title.setBounds(120, 20, 250, 30);

        // ==========================
        // Add Transaction Button
        // ==========================
        JButton addBtn = new JButton("Add Transaction");
        addBtn.setBounds(150, 80, 180, 35);

        addBtn.addActionListener(e -> {
            new AddTransactionFrame().setVisible(true);
        });

        // ==========================
        // View Transactions Button
        // ==========================
        JButton viewBtn = new JButton("View Transactions");
        viewBtn.setBounds(150, 140, 180, 35);

        viewBtn.addActionListener(e -> {
            new ViewTransaction().setVisible(true);
        });

        // ==========================
        // Detect Fraud Button
        // ==========================
        JButton fraudBtn = new JButton("Detect Fraud");
        fraudBtn.setBounds(150, 200, 180, 35);

        fraudBtn.addActionListener(e -> {

            if (TransactionStore.transactions.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "No transactions available!",
                        "Fraud Detection",
                        JOptionPane.INFORMATION_MESSAGE);

                return;
            }

            StringBuilder result = new StringBuilder();

            for (Transaction t : TransactionStore.transactions) {

                String status = FraudDetector.detectFraud(t);

                result.append("Sender : ")
                        .append(t.getSenderName())
                        .append("\n");

                result.append("Receiver : ")
                        .append(t.getReceiverName())
                        .append("\n");

                result.append("Amount : ₹")
                        .append(t.getAmount())
                        .append("\n");

                result.append("Status : ")
                        .append(status)
                        .append("\n");

                result.append("--------------------------------------\n");
            }

            JOptionPane.showMessageDialog(
                    this,
                    result.toString(),
                    "Fraud Detection Result",
                    JOptionPane.INFORMATION_MESSAGE);

        });

        // ==========================
        // Exit Button
        // ==========================
        JButton exitBtn = new JButton("Exit");
        exitBtn.setBounds(150, 260, 180, 35);

        exitBtn.addActionListener(e -> System.exit(0));

        add(title);
        add(addBtn);
        add(viewBtn);
        add(fraudBtn);
        add(exitBtn);

        setVisible(true);
    }
}