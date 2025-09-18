package com.java.swing.jdbc;
import java.sql.Connection;
import java.sql.DriverManager;

public class CreateConnnection {

		  
		private static Connection con = null;

	    public static Connection getConnection() {
	    	
	        try {
	            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
	            
	            String url = "jdbc:sqlserver://localhost:1435;databaseName=StudentDB;trustServerCertificate=true";
	            
	            String user = "sa";
	            String password= "12345";
	            
	            con = DriverManager.getConnection(url, user, password);

	            System.out.println("Connection established!");
	            
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        
	        return con;

	}
}
