package com.upi.service;

import com.upi.database.DatabaseConnection;
import com.upi.model.Transaction;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TransactionService {

    public void saveTransaction(Transaction transaction) {

        String sql = "INSERT INTO transactions " +
                "(sender_name, receiver_name, sender_upi, receiver_upi, amount, transaction_time, device_id, location, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {

            Connection connection = DatabaseConnection.getConnection();

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, transaction.getSenderName());
            ps.setString(2, transaction.getReceiverName());
            ps.setString(3, transaction.getSenderUpi());
            ps.setString(4, transaction.getReceiverUpi());
            ps.setDouble(5, transaction.getAmount());
            ps.setString(6, transaction.getTransactionTime());
            ps.setString(7, transaction.getDeviceId());
            ps.setString(8, transaction.getLocation());
            ps.setString(9, transaction.getStatus());

            ps.executeUpdate();

            System.out.println("Transaction Saved Successfully!");

            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
