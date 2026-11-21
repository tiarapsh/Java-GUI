package com.mycompany.Exercises;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Exercise3 {
    public static void main(String[] args) {
        // Frame
        JFrame frame = new JFrame("Two Input TextField");
        frame.setSize(400, 250);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Input Label 1
        JLabel label1 = new JLabel("Number 1:");
        label1.setBounds(20, 20, 120, 25);
        frame.add(label1);

        // TextField Input 1
        JTextField input1 = new JTextField();
        input1.setBounds(150, 20, 120, 25);
        frame.add(input1);

        // Input Label 2
        JLabel label2 = new JLabel("Number 2:");
        label2.setBounds(20, 60, 120, 25);
        frame.add(label2);

        // TextField Input 2
        JTextField input2 = new JTextField();
        input2.setBounds(150, 60, 120, 25);
        frame.add(input2);

        // Button
        JButton button = new JButton("Show");
        button.setBounds(20, 100, 120, 30);
        frame.add(button);

        // TextField Output
        JTextField output = new JTextField();
        output.setBounds(150, 100, 200, 30);
        output.setEditable(false); // Cannot be edited
        frame.add(output);

        // Button events
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String number1 = input1.getText();
                String number2 = input2.getText();

                // Show a combination of the two
                output.setText("Input 1: " + number1 + " | Input 2: " + number2);
            }
        });

        frame.setVisible(true);
    }
}