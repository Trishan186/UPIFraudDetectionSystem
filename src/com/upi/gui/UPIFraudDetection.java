package com.upi.gui;

import javax.swing.*;

public class UPIFraudDetection extends JFrame {

    private JButton btnViewTransaction;

    public UPIFraudDetection() {
        initComponents();
    }

    private void initComponents() {

        btnViewTransaction = new JButton("View Transaction");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        btnViewTransaction.setBounds(100, 100, 160, 30);
        add(btnViewTransaction);

        // 🔥 THIS IS THE IMPORTANT CONNECTION
        btnViewTransaction.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewTransactionActionPerformed(evt);
            }
        });

        setSize(400, 300);
        setLocationRelativeTo(null);
    }

    private void btnViewTransactionActionPerformed(java.awt.event.ActionEvent evt) {
        System.out.println("CLICK WORKING");

        ViewTransaction vt = new ViewTransaction();
        vt.setLocationRelativeTo(null);
        vt.setVisible(true);
    }

    public static void main(String[] args) {
        new UPIFraudDetection().setVisible(true);
    }
}