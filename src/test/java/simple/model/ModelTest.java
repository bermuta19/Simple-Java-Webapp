package simple.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.sql.Date;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

/**
 * tests all getters and setters of ParkData
 * 
 * @author ncurtis
 *
 */
public class ModelTest {

	/**
	 * tests all getters of ParkData with helper function checkEntriesEquals
	 */
	@Test
	public void getters() {
		Date currentTime = Date.valueOf(LocalDate.now());
		ParkData entry = new ParkData(1, "Mt. Douglas Park", currentTime, "Emerald Ash Borer", true, 3);
		checkEntriesEquals(entry, 1, "Mt. Douglas Park", currentTime, "Emerald Ash Borer", true, 3);
	}

	/**
	 * tests all setters of parkData with helper function checkEntriesEquals
	 */
	@Test
	public void setters() {
		ParkData entry = new ParkData(2, "Mt.Tolmie", Date.valueOf("2019-01-26"), "ScotchBroom", false, 4);
		entry.setId(1);
		entry.setPark("Mt. Douglas Park");
		entry.setDate(Date.valueOf("2020-02-28"));
		entry.setSpecies("Scotch Broom");
		entry.setProvenInPark(true);
		entry.setUsers(3);
		checkEntriesEquals(entry, 1, "Mt. Douglas Park", Date.valueOf("2020-02-28"), "Scotch Broom", true, 3);

	}

	public void checkEntriesEquals(ParkData entry, int id, String park, Date date, String species, boolean provenInPark,
			int users) {
		assertEquals(entry.getId(), id);
		assertEquals(entry.getPark(), park);
		assertEquals(entry.getDate(), date);
		assertEquals(entry.getSpecies(), species);
		assertEquals(entry.getProvenInPark(), provenInPark);
		assertEquals(entry.getUsers(), users);
	}

}