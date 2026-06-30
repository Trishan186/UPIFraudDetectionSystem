package com.upi.gui;
import com.upi.model.Transaction;
public class FraudDetector {

    public static String detectFraud(Transaction t) {

        if (t.getAmount() > 50000) {
            return "FRAUD DETECTED - High Amount";
        }

        if (t.getSenderUpi().trim().isEmpty()) {
            return "FRAUD DETECTED - Sender UPI Missing";
        }

        if (t.getReceiverUpi().trim().isEmpty()) {
            return "FRAUD DETECTED - Receiver UPI Missing";
        }

        if (t.getDeviceId().trim().isEmpty()) {
            return "FRAUD DETECTED - Device ID Missing";
        }

        if (t.getLocation().trim().isEmpty()) {
            return "FRAUD DETECTED - Location Missing";
        }

        return "SAFE TRANSACTION";
    }
}