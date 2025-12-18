package simple.controller.Database;

import java.sql.Connection;
import java.sql.SQLException;

import javax.naming.NamingException;

import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.mockito.junit.jupiter.MockitoExtension;

/**
 * tests the DatabaseConnectionManager to see if it can get a valid connection
 * 
 * @author ncurtis
 *
 */
@ExtendWith(MockitoExtension.class)
public class DataConnectionManagerTest {

	/**
	 * Gets connection, checks it its valid, closes connection afterwards
	 * 
	 * @throws SQLException
	 * @throws NamingException
	 */
	@Test
	public void getConnection() throws SQLException, NamingException {

		Connection conn = DataConnectionManager.getConnection();
		assertNotNull(conn, "connection shouldnt be null");
		assertTrue(conn.isValid(2), "Connection should be valid");
		assertFalse(conn.isClosed(), "Connection should be open");
		DataConnectionManager.closeConnection(conn);

	}

}