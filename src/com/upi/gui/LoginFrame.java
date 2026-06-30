package com.upi.gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame implements ActionListener {

    JTextField userField;
    JPasswordField passField;
    JButton loginButton;

    public LoginFrame() {

        setTitle("UPI Fraud Detection System");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("UPI Fraud Detection System");
        title.setBounds(90, 20, 250, 30);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 70, 100, 25);

        userField = new JTextField();
        userField.setBounds(150, 70, 180, 25);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 110, 100, 25);

        passField = new JPasswordField();
        passField.setBounds(150, 110, 180, 25);

        loginButton = new JButton("Login");
        loginButton.setBounds(140, 170, 100, 30);

        loginButton.addActionListener(this);

        add(title);
        add(userLabel);
        add(userField);
        add(passLabel);
        add(passField);
        add(loginButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String username = userField.getText();
        String password = new String(passField.getPassword());

        if (username.equals("admin") && password.equals("admin123")) {

            JOptionPane.showMessageDialog(this, "Login Successful!");

            new Dashboard();

            dispose();

        } else {

            JOptionPane.showMessageDialog(this, "Invalid Username or Password");

        }
    }
}
