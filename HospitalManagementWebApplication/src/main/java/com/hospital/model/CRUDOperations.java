package com.hospital.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CRUDOperations {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// Step 1 :Register the JDBC driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		// Step 2 : Creating Connection object
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jfs_122", "root", "user");
		
		// Step 3 : Creating Statement object
		PreparedStatement stmt = con.prepareStatement("insert into student values(?, ?, ?)");
		
		stmt.setInt(1,  4);
		stmt.setString(2,  "Sadiq");
		stmt.setString(3,  "HYD");
		
		stmt.addBatch();
		
		// Step 4 : Execute SQL query
		//int result = stmt.executeUpdate();
		
		stmt.setInt(1,  5);
		stmt.setString(2,  "ABC");
		stmt.setString(3,  "Bangalore");
		
		stmt.addBatch();

		stmt.executeBatch();
		
		// Step 4 : Execute SQL query
		ResultSet rs = stmt.executeQuery("select * from student");
		
		stmt.executeUpdate("insert into address values('Hyderabad', 'TG')");
		
		con.commit();
		System.out.println(rs);	
		
		while(rs.next()) {
			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));
			System.out.println(rs.getString(3));
			System.out.println();			
		}
		
		int result = stmt.executeUpdate("delete from new_table where student_id = 1");
		
		System.out.println(result);
		
		// Step 5 : close the connection object
		//con.close();
		
		int result1 = stmt.executeUpdate("INSERT INTO student VALUES(2, 'Raju', 'Hyderabad')");
		
		System.out.println(result1);
		
		int result2 = stmt.executeUpdate("update student set student_address = 'KPHB' where student_id = 2");
		
		System.out.println(result2);	
	}

}
