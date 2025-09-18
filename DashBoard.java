package com.java.swing.jdbc;
import javax.swing.*;



public class DashBoard {

    public static void main(String[] args) {
    	
        JFrame frame = new JFrame("Student Management System");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Add Student Button
        JButton addBtn = new JButton("Add User");
        addBtn.setBounds(150, 50, 200, 40);
        frame.add(addBtn);

        // Delete Student Button
        JButton delBtn = new JButton("Delete User");
        delBtn.setBounds(150, 110, 200, 40);
        frame.add(delBtn);

        // Update Student Button
        JButton updateBtn = new JButton("Update User");
        updateBtn.setBounds(150, 170, 200, 40);
        frame.add(updateBtn);

        // Retrieve Students Button
        JButton retrieveBtn = new JButton("View All User");
        retrieveBtn.setBounds(150, 230, 200, 40);
        frame.add(retrieveBtn);

        // --- Button Actions ---
        addBtn.addActionListener(e -> StudentForm.addUser());      
        delBtn.addActionListener(e -> DeleteUser.deleteUser());
        updateBtn.addActionListener(e -> UpdataForm.updataUser());   
        retrieveBtn.addActionListener(e -> RetriveAllStudent.getAllUser());
        frame.setVisible(true);
    }

}
