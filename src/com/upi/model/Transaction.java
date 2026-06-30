package com.upi.model;

public class Transaction {

    private String senderName;
    private String receiverName;
    private String senderUpi;
    private String receiverUpi;
    private double amount;
    private String transactionTime;
    private String deviceId;
    private String location;
    private String status;

    public Transaction(String senderName,
                       String receiverName,
                       String senderUpi,
                       String receiverUpi,
                       double amount,
                       String transactionTime,
                       String deviceId,
                       String location,
                       String status) {

        this.senderName = senderName;
        this.receiverName = receiverName;
        this.senderUpi = senderUpi;
        this.receiverUpi = receiverUpi;
        this.amount = amount;
        this.transactionTime = transactionTime;
        this.deviceId = deviceId;
        this.location = location;
        this.status = status;
    }

    public String getSenderName() {
        return senderName;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public String getSenderUpi() {
        return senderUpi;
    }

    public String getReceiverUpi() {
        return receiverUpi;
    }

    public double getAmount() {
        return amount;
    }

    public String getTransactionTime() {
        return transactionTime;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public String getLocation() {
        return location;
    }

    public String getStatus() {
        return status;
    }
}