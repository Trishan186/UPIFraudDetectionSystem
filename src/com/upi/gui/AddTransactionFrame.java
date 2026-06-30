package com.upi.gui;

import javax.swing.*;
import com.upi.model.Transaction;
import com.upi.model.TransactionStore;

public class AddTransactionFrame extends JFrame {

    public AddTransactionFrame() {

        setTitle("Add Transaction");
        setSize(450, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("Add New Transaction");
        title.setBounds(140, 20, 200, 30);

        JLabel sName = new JLabel("Sender Name:");
        sName.setBounds(30, 70, 120, 25);

        JTextField senderName = new JTextField();
        senderName.setBounds(170, 70, 200, 25);

        JLabel rName = new JLabel("Receiver Name:");
        rName.setBounds(30, 110, 120, 25);

        JTextField receiverName = new JTextField();
        receiverName.setBounds(170, 110, 200, 25);

        JLabel sUpi = new JLabel("Sender UPI:");
        sUpi.setBounds(30, 150, 120, 25);

        JTextField senderUpi = new JTextField();
        senderUpi.setBounds(170, 150, 200, 25);

        JLabel rUpi = new JLabel("Receiver UPI:");
        rUpi.setBounds(30, 190, 120, 25);

        JTextField receiverUpi = new JTextField();
        receiverUpi.setBounds(170, 190, 200, 25);

        JLabel amount = new JLabel("Amount:");
        amount.setBounds(30, 230, 120, 25);

        JTextField amountField = new JTextField();
        amountField.setBounds(170, 230, 200, 25);

        JLabel device = new JLabel("Device ID:");
        device.setBounds(30, 270, 120, 25);

        JTextField deviceField = new JTextField();
        deviceField.setBounds(170, 270, 200, 25);

        JLabel location = new JLabel("Location:");
        location.setBounds(30, 310, 120, 25);

        JTextField locationField = new JTextField();
        locationField.setBounds(170, 310, 200, 25);

        JButton save = new JButton("Save");
        save.setBounds(150, 380, 120, 35);

        save.addActionListener(e -> {

            String sender = senderName.getText().trim();
            String receiver = receiverName.getText().trim();
            String senderUPI = senderUpi.getText().trim();
            String receiverUPI = receiverUpi.getText().trim();
            String amountText = amountField.getText().trim();
            String deviceID = deviceField.getText().trim();
            String locationText = locationField.getText().trim();

            if (sender.isEmpty() || receiver.isEmpty()
                    || senderUPI.isEmpty() || receiverUPI.isEmpty()
                    || amountText.isEmpty()
                    || deviceID.isEmpty()
                    || locationText.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);

                return;
            }

            try {

                double amountValue = Double.parseDouble(amountText);

                Transaction transaction = new Transaction(
                        sender,
                        receiver,
                        senderUPI,
                        receiverUPI,
                        amountValue,
                        "Today",
                        deviceID,
                        locationText,
                        "Pending"
                );

                TransactionStore.transactions.add(transaction);

                JOptionPane.showMessageDialog(
                        this,
                        "Transaction Saved Successfully!\n\nTotal Transactions : "
                                + TransactionStore.transactions.size());

                senderName.setText("");
                receiverName.setText("");
                senderUpi.setText("");
                receiverUpi.setText("");
                amountField.setText("");
                deviceField.setText("");
                locationField.setText("");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Amount must be a number!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);

            }

        });

        add(title);
        add(sName);
        add(senderName);
        add(rName);
        add(receiverName);
        add(sUpi);
        add(senderUpi);
        add(rUpi);
        add(receiverUpi);
        add(amount);
        add(amountField);
        add(device);
        add(deviceField);
        add(location);
        add(locationField);
        add(save);

        setVisible(true);
    }
}