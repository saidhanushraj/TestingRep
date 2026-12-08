package datadriventesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class DataBaseConnectionUsingJDBC {

	public static void main(String[] args) throws Throwable {
		
		//load and register the database driver
		Driver dref=new Driver();
		DriverManager.registerDriver(dref);
		
		//connect to database
		Connection conn=null;
		try {
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","root");
		
			//create sql statements
			Statement st=conn.createStatement();
		
			//execute the sql query
			ResultSet rst=st.executeQuery("Select * from emp");
		
			while(rst.next()) {
				System.out.println(rst.getString(1)+"\t"+rst.getString(2)+"\t"+rst.getString(3)+"\t"+rst.getString(4)+"\t"+rst.getString(5));
			}
		}
		catch(SQLException s)
		{
			System.out.println("execption handled");
		}
		finally {
			//close the connection
			conn.close();
		}
	
	}

}
