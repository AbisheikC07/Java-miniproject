package com.hostel;

import javax.swing.*;
import java.awt.*;

class Mod5 {
    public void showGUI() {
        JFrame frame = new JFrame("Hostel Room Allocation System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 250);

        JLabel title = new JLabel("Welcome to Hostel Room Allocation", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));

        JButton allocateBtn = new JButton("Allocate Room");
        JButton exitBtn = new JButton("Exit");

        allocateBtn.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Room allocated successfully!"));
        exitBtn.addActionListener(e -> System.exit(0));

        frame.setLayout(new GridLayout(3, 1));
        frame.add(title);
        frame.add(allocateBtn);
        frame.add(exitBtn);

        frame.setVisible(true);
    }
}
