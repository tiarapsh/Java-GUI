package com.mycompany.Exercises;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Exercise4 {
    public static void main(String[] args) {
        // Frame
        JFrame frame = new JFrame("Button Variation");
        frame.setSize(420, 320);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Input Label 1
        JLabel label1 = new JLabel("Number 1:");
        label1.setBounds(20, 20, 120, 25);
        frame.add(label1);

        // Input 1
        JTextField input1 = new JTextField();
        input1.setBounds(150, 20, 150, 25);
        frame.add(input1);

        // Input Label 2
        JLabel label2 = new JLabel("Number 2:");
        label2.setBounds(20, 60, 120, 25);
        frame.add(label2);

        // Input 2
        JTextField input2 = new JTextField();
        input2.setBounds(150, 60, 150, 25);
        frame.add(input2);

        // Output
        JTextField output = new JTextField();
        output.setBounds(20, 100, 280, 30);
        output.setEditable(false);
        frame.add(output);

        // ======================================================
        // BUTTON VARIATIONS
        // ======================================================
        // Button 1: SHOW
        JButton btnDisplay = new JButton("Show");
        btnDisplay.setBounds(20, 150, 120, 30);
        frame.add(btnDisplay);

        // Button 2: DELETE
        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(150, 150, 120, 30);
        frame.add(btnDelete);

        // Button 3: CLEAR OUTPUT
        JButton btnEmpty = new JButton("Empty");
        btnEmpty.setBounds(20, 190, 120, 30);
        frame.add(btnEmpty);

        // Button 4: EXIT
        JButton btnOut = new JButton("Out");
        btnOut.setBounds(150, 190, 120, 30);
        frame.add(btnOut);

        // ======================================================
        // EVENT HANDLER BUTTON
        // ======================================================
        // 1. Show Input
        btnDisplay.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String a1 = input1.getText();
                String a2 = input2.getText();
                output.setText("Input 1 = " + a1 + " | Input 2 = " + a2);
            }
        });

        // 2. Delete Input (clears the input text field)
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                input1.setText("");
                input2.setText("");
                output.setText("Input has been deleted.");
            }
        });

        // 3. Clear Output
        btnEmpty.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                output.setText("");
            }
        });

        // 4. Exit the App
        btnOut.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        frame.setVisible(true);
    }
}