package DataBaseUtility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class databasefileutility {
	Connection con;
	 
	public void getDBconnection(String url,String username,String password) {
		
		try {
			
			Driver driver=new Driver();
			
			DriverManager.registerDriver(driver);
			Connection con = DriverManager.getConnection(url, username, password);
			
			
		}catch(Exception e) {
			
			
		}
	}
public void getDBconnection() {
		
		try {
			
			Driver driver=new Driver();
			
			DriverManager.registerDriver(driver);
			Connection con = DriverManager.getConnection("jsbc:mysql://localhost:3306/projects","root","root");
			
			
		}catch(Exception e) {
			
			
		}
	}
	public void closeDbconnection() throws SQLException {
		try {
	con.close();
		}catch(Exception e) {
			
			
		}
	}
	
	public ResultSet executeSelectQuery(String query) throws Throwable {
		ResultSet result=null;
		try {
		Statement stat = con.createStatement();
		 result = stat.executeQuery(query);

		
	}catch(Exception e){
		
		
	}
		return result;
	}
	public int executenonSelectQuery(String query) {
		int result=0;
		try {
			Statement stat = con.createStatement();
			 result = stat.executeUpdate(query);

			
		}catch(Exception e){
			
			
		}
			return result;
		}
		
		
	}

