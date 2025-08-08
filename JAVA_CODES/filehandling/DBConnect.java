package filehandling;
 
import java.sql.*;
 
public class DBConnect
{
public static void main(String[] args)
	{
 
	try {
		//Load JDBC Driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		//Establish connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "Anshudivya@26");
		
String sql="UPDATE patients SET name=? WHERE name=?";
		
		PreparedStatement pstmt=con.prepareStatement(sql);
 
		pstmt.setString(1, "Sai Manjeera");
		pstmt.setString(2, "Manjeera");
		int rows=pstmt.executeUpdate();
		
		System.out.println("Patient name updated successfully");
		con.close();
	    }
	catch (Exception e)
	{
	e.printStackTrace();
			
	}
	}
}
 