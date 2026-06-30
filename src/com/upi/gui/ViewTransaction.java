package com.upi.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.upi.model.Transaction;
import com.upi.model.TransactionStore;

public class ViewTransaction extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public ViewTransaction() {

        setTitle("View Transactions");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel();

        model.addColumn("Sender");
        model.addColumn("Receiver");
        model.addColumn("Sender UPI");
        model.addColumn("Receiver UPI");
        model.addColumn("Amount");
        model.addColumn("Time");
        model.addColumn("Device ID");
        model.addColumn("Location");
        model.addColumn("Status");

        table = new JTable(model);

        for (Transaction t : TransactionStore.transactions) {

            model.addRow(new Object[]{
                    t.getSenderName(),
                    t.getReceiverName(),
                    t.getSenderUpi(),
                    t.getReceiverUpi(),
                    t.getAmount(),
                    t.getTransactionTime(),
                    t.getDeviceId(),
                    t.getLocation(),
                    t.getStatus()
            });

        }

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane);

        setVisible(true);
    }
}