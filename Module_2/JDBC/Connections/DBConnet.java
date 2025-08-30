package Connections;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class DBConnet {

	public static void main(String[] args) 
	{
		String url = "jdbc:mysql://localhost:3306/Test_DB"; 
		String user = "root" ;
		String password = "MysqlSasikumar@123" ;
		
		try 
		{
			Connection conn = DriverManager.getConnection(url,user,password) ;
			System.out.println("Connections Established");
			
			Statement stmt = conn.createStatement();
			
			String query = "SELECT * FROM department" ;
			ResultSet rs = stmt.executeQuery(query);
			
			while (rs.next()) {
                int id = rs.getInt("Department_Id"); 
                String name = rs.getString("Department_Name"); 
                System.out.println("ID: " + id + ", Name: " + name);
            }
			
			DatabaseMetaData dbmd = conn.getMetaData();
			System.out.println(dbmd.supportsTransactions());
			
			rs.close();
			stmt.close();
			conn.close();
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
	}

}
