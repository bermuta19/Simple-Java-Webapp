package simple.controller.Database;

import java.sql.SQLException;

import javax.naming.NamingException;
import org.nfis.db.PostgresConnectionManager;
import org.nfis.db.TomcatConnectionManager;
import org.tinylog.Logger;
import org.nfis.db.ConnectionManager;

import java.sql.Connection;

/**
 * Data connection manager, handles the connection manager for the database
 * manager
 * 
 * @author ncurtis
 *
 */
public class DataConnectionManager {
	static String serverName;
	static String databaseName;
	static int portNumber;
	static String user;
	static String password;
	static ConnectionManager manager;

	/**
	 * initializer for connection manager org.nfis.db
	 * 
	 * @throws NamingException
	 * @throws SQLException
	 */
	public static void initialize() throws SQLException, NamingException {
		manager = new TomcatConnectionManager("java:/comp/env", "jdbc/dbcp");
		Logger.debug("TomcatConnectionManager Setup");
	}

	/**
	 * Gets a connection from the connection manager if it exists if the connection
	 * manager doesnt exist then create a manager
	 * 
	 * @return connection from Connection Manager
	 * @throws NamingException
	 * @throws SQLException    if connection fails
	 */
	public static Connection getConnection() throws SQLException, NamingException {

		if (manager == null) {
			Logger.debug("Manager Initialized");
			initialize();
		}
		return manager.getConnection();
	}

	/**
	 * close the connection given in the parameter
	 * 
	 * @param conn
	 */
	public static void closeConnection(Connection conn) {
		manager.closeConnection(conn);

	}

}