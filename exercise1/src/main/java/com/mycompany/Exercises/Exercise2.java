package com.mycompany.Exercises;

import javax.swing.*;
import java.awt.event.*;

public class Exercise2 {
    public static void main(String[] args) {
        // Creating a JFrame
        JFrame frame = new JFrame("JLtable example");
        frame.setSize(350, 250);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // JLabel instructions
        JLabel label = new JLabel("Enter Number:");
        label.setBounds(20, 20, 120, 25);
        frame.add(label);
        // TextField input
        JTextField textField = new JTextField();
        textField.setBounds(150, 20, 120, 25);
        frame.add(textField);

        // Button to display results
        JButton btnDisplay = new JButton("Show");
        btnDisplay.setBounds(20, 60, 120, 30);
        frame.add(btnDisplay);

        // Result labels
        JLabel lblResult = new JLabel("Result: -");
        lblResult.setBounds(150, 60, 150, 30);
        frame.add(lblResult);
        // Button events
        btnDisplay.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String input = textField.getText();
                // Take the input content
                lblResult.setText("Result: " + input);
                // Show results
            }
        });
        frame.setVisible(true);
    }
}
