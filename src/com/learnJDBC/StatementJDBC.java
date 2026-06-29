package com.learnJDBC;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StatementJDBC {

	public static void main(String[] args) throws ClassNotFoundException, SQLException{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBCMySQL","root","harshinikalluri");
		
		Statement stmt = con.createStatement();
		ResultSet rs = stmt.executeQuery("select * from STUDENTS");
		
		while(rs.next()) {
			
			System.out.println("");

			int ID = rs.getInt("ID");
			String NAME = rs.getString("name");
			String DEPT = rs.getString("DEPT");
			
			System.out.println("Student ID : "+ID);		
			System.out.println("Student NAME : "+NAME);
			System.out.println("Student DEPT : "+DEPT);
			
			System.out.println("");



		}
		rs.close();
		stmt.close();
		con.close();


		

	}

}