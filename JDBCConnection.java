package jdbcmysql;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCConnection {

	Connection con=null;
	
	public Connection getConnection() {
		try {
			String url = "jdbc:mysql://localhost:3306/java_selenium";
			String username="root";
			String password="Shabnam@2002";
			
			Class.forName(password);
			con = DriverManager.getConnection(url,username,password);
			
		}catch(Exception e) {
			System.out.println("Connection failed");
			e.printStackTrace();
			
		}
		return con;
	}
}
