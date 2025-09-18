package com.java.swing.jdbc;


import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class UpdataForm {
	
	 public static void updataUser() {
		 
		 JFrame frame = new JFrame("Update Form");
		  frame.setLayout(null);
		  frame.setSize(400, 400);
		  frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		   
		   // Roll No
	        JLabel rollLabel = new JLabel("Roll No:");
	        rollLabel.setBounds(50, 50, 100, 30);
	        frame.add(rollLabel);
	        
	        JTextField rollField = new JTextField();
	        rollField.setBounds(150, 50, 150, 30);
	        frame.add(rollField);

	        // Name
	        JLabel nameLabel = new JLabel("Name:");
	        nameLabel.setBounds(50, 90, 100, 30);
	        frame.add(nameLabel);
	        
	        JTextField nameField = new JTextField();
	        nameField.setBounds(150, 90, 150, 30);
	        frame.add(nameField);

	        // Class
	        JLabel classLabel = new JLabel("Class:");
	        classLabel.setBounds(50, 130, 100, 30);
	        frame.add(classLabel);
	        
	        JTextField classField = new JTextField();
	        classField.setBounds(150, 130, 150, 30);
	        frame.add(classField);
	        
	        // Address
	        JLabel addLabel = new JLabel("Address:");
	        addLabel.setBounds(50, 170, 100, 30);
	        frame.add(addLabel);
	        
	        JTextField addField= new JTextField();
	        addField.setBounds(150, 170, 150, 30);
	        frame.add(addField);
	        
	        // Marks
	        JLabel marksLabel = new JLabel("Marks:");
	        marksLabel.setBounds(50, 210, 100, 30);
	        frame.add(marksLabel);
	        
	        JTextField marksField = new JTextField();
	        marksField.setBounds(150, 210, 150, 30);
	        frame.add(marksField);
	        
	        JButton button = new JButton("Update Btn");
	        button.setBounds(150, 260, 120, 30);
	        frame.add(button);
	        
            JButton dashBoard = new JButton("DashBoard");
            dashBoard.setBounds(150, 300, 120, 30); 
            frame.add(dashBoard);                  
            
             
	         
	        button.addActionListener(e  -> {
	         	   
	         	
	         	   int rollnumber = Integer.parseInt(rollField.getText());
	         	   String name = nameField.getText();
	         	   String  classname = classField.getText();
	         	   String address = addField.getText();
	         	   int marks = Integer.parseInt(marksField.getText());
	         	   
	         	   
	         		  JdbcCrud dao = new JdbcCrud();

	         	   UserEntity user = new UserEntity(rollnumber, name, classname, address, marks);
	         	   dao.updateUser(user);
	         	   
	         	    if(dao != null) {
	         	    	System.out.println("User Successfully Updated ");
	         	    	
	         	    	
	         	    
	         	    }});
	        
	        
	        dashBoard.addActionListener(e ->{
      	      DashBoard.main(null);
      });
       
	        
			   frame.setVisible(true);

	        
	 }
	 
	

}
