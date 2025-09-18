package com.java.swing.jdbc;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class DeleteUser {
	
           public static void deleteUser(){
        	   
        	  JFrame frame = new JFrame("Delete Form");
        	  frame.setLayout(null);
        	  frame.setSize(400, 400);
              frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        	  
        	  JLabel  userId = new JLabel("UserId");
              userId.setBounds(30, 50, 80, 30);
        	  frame.add(userId);
        	  
        	  JTextField userField = new JTextField();
        	  userField.setBounds(120, 50, 120, 30);
        	   frame.add(userField);
        	  
        	   
        	    JButton deleteBtn = new JButton("Delete Id");
        	    deleteBtn.setBounds(120, 100, 120, 30);
                frame.add(deleteBtn);
        	   
                JButton dashBoard = new JButton("DashBoard");
                dashBoard.setBounds(120, 140, 120, 30); 
                frame.add(dashBoard);                  
                
                 
                deleteBtn.addActionListener(e ->{
                	int id = Integer.parseInt(userField.getText());
                      
                	 JdbcCrud dao = new JdbcCrud();
                     dao.deleteUser(id);  
                     if(dao != null) {
                    	 System.out.println("Successfully Delete Id " + id);
                     }
                	
                });
        			 
                dashBoard.addActionListener(e ->{
          	      DashBoard.main(null);
          });
           
        	 frame.setVisible(true);
        	  
 			
		}	    
	   

}
