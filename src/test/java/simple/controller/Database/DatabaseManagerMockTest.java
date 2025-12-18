package simple.controller.Database;

import static org.mockito.Mockito.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.Date;

import javax.naming.NamingException;

import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.tinylog.Logger;

import simple.model.ParkData;

import org.nfis.db.ConnectionManager;

/**
 * Tests all of DatabaseManagers functions using mocks
 * 
 * @author ncurtis
 *
 */
@ExtendWith(MockitoExtension.class)
public class DatabaseManagerMockTest {

	@Mock
	private Connection connmock;

	@Mock
	private PreparedStatement stmtmock;

	@Mock
	private ResultSet rsmock;

	@Mock
	private ConnectionManager managermock;

	MockedStatic<DataConnectionManager> DCMMocked;

	/**
	 * mock the database connection manager to feed mocked data throughout functions
	 * mock prepared statement call which is constant in each test
	 * 
	 * @throws SQLException
	 */
	@BeforeEach
	public void init() throws SQLException {
		DCMMocked = Mockito.mockStatic(DataConnectionManager.class);
		DCMMocked.when(() -> DataConnectionManager.getConnection()).thenReturn(connmock);
		when(connmock.prepareStatement(any(String.class))).thenReturn(stmtmock);
	}

	/**
	 * close each mocked data connection manager after each test reset mocks to
	 * clear verify results
	 * 
	 * @throws SQLException
	 */
	@AfterEach
	public void teardownEach() throws SQLException {
		DCMMocked.close();
		Mockito.reset(connmock);
		Mockito.reset(stmtmock);
	}

	/**
	 * Test update proven executes all expected functions
	 * 
	 * @throws Exception
	 */
	@Test
	public void updateProvenMocked() throws Exception {
		String expectedSql = "update ncurtis.invasivespeciessightings set ProvenInPark = ? where park = ? and species = ?";

		DatabaseManager.UpdateProven("Mt. Douglas Park", "Scotch Broom", true);

		verify(connmock).prepareStatement(expectedSql);
		verify(stmtmock).setBoolean(1, true);
		verify(stmtmock).setString(2, "Mt. Douglas Park");
		verify(stmtmock).setString(3, "Scotch Broom");
		verify(stmtmock).executeUpdate();

	}

	/**
	 * Test insert Data without updating proveninpark executes all expected
	 * functions
	 * 
	 * @throws SQLException
	 * @throws IllegalArgumentException
	 * @throws NamingException
	 */
	@Test
	public void insertDataNoUpdateMocked() throws SQLException, IllegalArgumentException, NamingException {
		String expectedSql = "insert into ncurtis.invasivespeciessightings (park, date, species, proveninpark, users) values (?,?,?,?,?)";
		String park = "Mt. Tolmie";
		Date date = Date.valueOf("2013-09-04");
		String species = "Scotch Broom";
		boolean proveninpark = false;
		int users = 2;
		when(stmtmock.executeUpdate()).thenReturn(1);

		DatabaseManager.InsertData(park, date, species, proveninpark, users);

		verify(connmock).prepareStatement(expectedSql);
		verify(stmtmock).setString(1, park);
		verify(stmtmock).setDate(2, date);
		verify(stmtmock).setString(3, species);
		verify(stmtmock).setBoolean(4, proveninpark);
		verify(stmtmock).setInt(5, users);
		verify(stmtmock).executeUpdate();
	}

	/**
	 * Test insertData executes all expected functions
	 * 
	 * @throws SQLException
	 * @throws IllegalArgumentException
	 * @throws NamingException
	 */
	@Test
	public void insertDataWithUpdateMocked() throws SQLException, IllegalArgumentException, NamingException {
		String expectedSql = "insert into ncurtis.invasivespeciessightings (park, date, species, proveninpark, users) values (?,?,?,?,?)";
		String park = "Mt. Tolmie";
		Date date = Date.valueOf("2013-09-04");
		String species = "Scotch Broom";
		boolean proveninpark = true;
		int users = 2;
		when(stmtmock.executeUpdate()).thenReturn(1);

		DatabaseManager.InsertData(park, date, species, proveninpark, users);

		verify(connmock).prepareStatement(expectedSql);
		verify(stmtmock).setString(1, park);
		verify(stmtmock).setDate(2, date);
		verify(stmtmock, times(2)).setString(3, species);
		verify(stmtmock).setBoolean(4, proveninpark);
		verify(stmtmock).setInt(5, users);
		verify(stmtmock).setBoolean(1, proveninpark);
		verify(stmtmock).setString(2, park);
		verify(stmtmock, times(2)).executeUpdate();

	}

	/**
	 * Test RemoveEntry executes all expected functions
	 * 
	 * @throws SQLException
	 * @throws NamingException
	 */
	@Test
	public void RemoveEntry() throws SQLException, NamingException {
		String expectedSql = "delete from ncurtis.invasivespeciessightings where id = ?";

		DatabaseManager.RemoveEntry(1);

		verify(connmock).prepareStatement(expectedSql);
		verify(stmtmock).setInt(1, 1);
		verify(stmtmock).executeUpdate();
	}

	/**
	 * Test SelectParksSpecies executes all expected functions
	 * 
	 * @throws SQLException
	 * @throws NamingException
	 */
	@Test
	public void SelectParksSpeciesMocked() throws SQLException, NamingException {
		String expectedSql = "select distinct on (species) park, Species, proveninpark FROM ncurtis.invasivespeciessightings  where park = ? ORDER BY species";
		when(stmtmock.executeQuery()).thenReturn(rsmock);
		when(rsmock.next()).thenReturn(true, false);

		DatabaseManager.SelectParksSpecies("Mt. Douglas Park");

		verify(connmock).prepareStatement(expectedSql);
		verify(stmtmock).setString(1, "Mt. Douglas Park");
		verify(stmtmock).executeQuery();
	}

	/**
	 * Test selectAll executes all expected functions
	 * 
	 * @throws SQLException
	 * @throws NamingException
	 */
	@Test
	public void selectAll() throws SQLException, NamingException {

		String expectedSql = "select * FROM ncurtis.invasivespeciessightings ORDER BY id limit 10 offset ?";

		when(rsmock.next()).thenReturn(true, false);
		when(connmock.createStatement()).thenReturn(stmtmock);
		when(stmtmock.executeQuery()).thenReturn(rsmock);
		when(rsmock.getInt(1)).thenReturn(1);
		when(rsmock.getString(2)).thenReturn("Mt. Tolmie");
		when(rsmock.getDate(3)).thenReturn(Date.valueOf("2023-08-07"));
		when(rsmock.getString(4)).thenReturn("Emerald Ash Borer");
		when(rsmock.getBoolean(5)).thenReturn(true);
		when(rsmock.getInt(6)).thenReturn(1);

		ArrayList<ParkData> result = DatabaseManager.SelectAll();

		for (ParkData i : result) {
			Logger.info(i.getId());
		}
		verify(connmock).prepareStatement(expectedSql);
		verify(stmtmock).executeQuery();
		assertEquals(result.get(0).getId(), 1);
	}

}