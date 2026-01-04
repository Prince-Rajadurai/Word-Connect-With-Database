package wordconnectproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DatabaseConnector {
	static Logger log = LogManager.getLogger();
	
	static final String url ="jdbc:mysql://localhost:3306/WordConnectDB";
	static final String user = "root";
	static final String password="Prince-zoho1";
	
	private static Connection connection;
	
	private DatabaseConnector() {}
	
    private static void createConnection(){
    	try {
			connection=DriverManager.getConnection(url,user,password);
			log.info("Connection created");
		} catch (SQLException e) {
			log.error("Connection creation failed: ",e.getMessage());
		}
    }

	public static Connection getConnection() {
		try {
            if (connection == null || connection.isClosed()) {
                createConnection();
            }
        } catch (SQLException e) {
            log.error("Connection check failed: ",e);
        }
        return connection;
    }
}
