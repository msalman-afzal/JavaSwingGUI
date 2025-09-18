package com.java.swing.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcCrud {
	
	 
	
	
		// Insert User
		  public void insertUser(UserEntity s) {
			  
		        String sql = "INSERT INTO studentInfo(rolNum, stuName, stuClass, stuAddress, marks) VALUES (?, ?, ?, ?, ?)";
		        try (
		        		
		        		Connection con = CreateConnnection.getConnection();
		             PreparedStatement ps = con.prepareStatement(sql)) {

		            ps.setInt(1, s.rolNum);
		            ps.setString(2, s.stuName);
		            ps.setString(3, s.stuClass);
		            ps.setString(4, s.stuAddress);
		            ps.setInt(5, s.marks);

		            ps.executeUpdate();
		            System.out.println("Student inserted!");
		            
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }
		  
		  
		  // Delete User  Id
		   public void deleteUser(int id) {
		        String query = "DELETE FROM studentInfo WHERE rolNum = ?";

		        try (Connection con = CreateConnnection.getConnection();
		             PreparedStatement ps = con.prepareStatement(query)) {

		            ps.setInt(1, id);  
		            int rowsDeleted = ps.executeUpdate();

		            if (rowsDeleted > 0) {
		                System.out.println("User deleted successfully!");
		            } else {
		                System.out.println("No user found with ID: " + id);
		            }

		        } catch (SQLException e) {
		            e.printStackTrace();
		        }
		    }

		   
	   /// Update The User 
		    public void updateUser(UserEntity user) {
		   String query = "UPDATE studentInfo SET stuName = ?, stuClass = ?, stuAddress = ?, marks = ? WHERE rolNum = ?";

		        try (Connection con = CreateConnnection.getConnection();
		             PreparedStatement ps = con.prepareStatement(query)) {

		            ps.setString(1, user.getStuName());
		            ps.setString(2, user.getStuClass());
		            ps.setString(3, user.getStuAddress());
		            ps.setInt(4, user.getMarks());
		            ps.setInt(5, user.getRolNum()); // WHERE clause ke liye

		            int rowsUpdated = ps.executeUpdate();

		            if (rowsUpdated > 0) {
		                System.out.println("User updated successfully!");
		            } else {
		                System.out.println("No user found with ID: " + user.getRolNum());
		            }

		        } catch (SQLException e) {
		            e.printStackTrace();
		        }
		    }
		    
		    
	        // Get all user 
		    public List<UserEntity> getAllUsers() {
		        List<UserEntity> usersList = new ArrayList<>();
		        String query = "SELECT * FROM studentInfo";

		        try (
		        		Connection con = CreateConnnection.getConnection();
		             PreparedStatement ps = con.prepareStatement(query);
		             ResultSet rs = ps.executeQuery()) {

		            while (rs.next()) {
		                UserEntity user = new UserEntity();
		                user.setRolNum(rs.getInt("rolNum"));
		                user.setStuName(rs.getString("stuName"));
		                user.setStuClass(rs.getString("stuClass"));
		                user.setStuAddress(rs.getString("stuAddress"));
		                user.setMarks(rs.getInt("marks"));

		                usersList.add(user);
		            }

		        } catch (SQLException e) {
		            e.printStackTrace();
		        }

		        return usersList;
		    }


}
