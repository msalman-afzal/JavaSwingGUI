package com.java.swing.jdbc;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class RetriveAllStudent {
	

    public static void getAllUser(){
        JFrame frame = new JFrame("All Students");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        
        
        JButton dashBoard = new JButton("DashBoard");
        dashBoard.setBounds(180, 150, 120, 30); 
        frame.add(dashBoard);                  
        

        String[] columns = {"Roll No", "Name", "Class", "Address", "Marks"};

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        
        JTable table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 20, 550, 300);
        frame.add(scrollPane);
        
     
         

         JdbcCrud dao = new JdbcCrud();
         
        List<UserEntity> students = dao.getAllUsers();  

        for (UserEntity s : students) {
            Object[] row = {
                    s.getRolNum(),
                    s.getStuName(),
                    s.getStuClass(),
                    s.getStuAddress(),
                    s.getMarks()
            };
            model.addRow(row);
        }
        
        dashBoard.addActionListener(e ->{
        	DashBoard.main(null);
        });
        frame.setVisible(true);
    }
}

