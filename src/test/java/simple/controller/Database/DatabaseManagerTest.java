package simple.controller.Database;

import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.Date;

import javax.naming.NamingException;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertNotEquals;

import simple.model.ParkData;

/**
 * Tests all of DatabaseManagers functions on database inserts a row to the
 * table, performs operations which detect or modify the entry and others
 * 
 * @author ncurtis
 *
 */
public class DatabaseManagerTest {
	private String park = "Mt. Douglas Park";
	private Date date = Date.valueOf("2013-09-04");
	private String species = "Scotch Broom";
	private boolean proveninpark = true;
	private int users = 2;

	/**
	 * Runs insertParks and checks the number of rows updated
	 * 
	 * @throws SQLException
	 * @throws IllegalArgumentException
	 * @throws NamingException
	 */
	@Test
	public void insertParks() throws SQLException, IllegalArgumentException, NamingException {

		int result = DatabaseManager.InsertData(park, date, species, proveninpark, users);
		assertNotEquals(result, 0);

	}

	/**
	 * Runs updateProven and checks number of rows updated
	 * 
	 * @throws SQLException
	 * @throws NamingException
	 */
	@Test
	public void updateProven() throws SQLException, NamingException {
		String expectedSql = "update ncurtis.invasivespeciessightings set ProvenInPark = ? where park = ? and species = ?";

		int result = DatabaseManager.UpdateProven(park, species, true);

		assertNotEquals(result, 0);
	}

	/**
	 * runs SelectParksSpecies and checks that the gathered entries match the
	 * expected
	 * 
	 * @throws SQLException
	 * @throws NamingException
	 */
	@Test
	public void SelectParksSpecies() throws SQLException, NamingException {
		String expectedSql = "select distinct on (species) park, Species, proveninpark FROM ncurtis.invasivespeciessightings  where park = ? ORDER BY species";

		ArrayList<ParkData> resultSet = DatabaseManager.SelectParksSpecies(park);

		for (ParkData entry : resultSet) {
			assertEquals(entry.getPark(), park);
		}
	}

	/**
	 * Runs selectAll and checks that the gathered entries exist
	 * 
	 * @throws SQLException
	 * @throws NamingException
	 */
	@Test
	public void selectAll() throws SQLException, NamingException {
		ArrayList<ParkData> result = DatabaseManager.SelectAll();
		assertNotEquals(result.size(), 0);

	}

	/**
	 * Runs countRows to count the number of rows in the table
	 * 
	 * @throws NamingException
	 * @throws SQLException
	 */
	@Test
	public void countRows() throws NamingException, SQLException {
		int rows = DatabaseManager.countRows();
		assertNotEquals(rows, 0);

	}

}