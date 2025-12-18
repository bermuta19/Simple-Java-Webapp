package simple.services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertThrows;
import java.sql.Date;
import java.time.LocalDate;
import java.util.Arrays;

import org.junit.jupiter.api.Test;

/**
 * Tests validator filters out and sanitizes values correctly
 * 
 * @author ncurtis
 *
 */
public class ValidatorTest {
	/**
	 * Tests validateDate filters out empty or null dates
	 */
	@Test
	public void validatorDateEmpty() {
		assertThrows(IllegalArgumentException.class, () -> {
			Validator.validateDate(null);
		});
		assertThrows(IllegalArgumentException.class, () -> {
			Validator.validateDate("");
		});
	}

	/**
	 * Tests validateDate filters out invalid formatting and content
	 */
	@Test
	public void validatorDateInvalidFormat() {
		assertThrows(IllegalArgumentException.class, () -> {
			Validator.validateDate("invalid");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			Validator.validateDate("2020-0909");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			Validator.validateDate("20200909");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			Validator.validateDate("202009-09");
		});
	}

	/**
	 * Tests validateDate filters out dates in the future
	 */
	@Test
	public void validatorDateInvalidDate() {
		String date1 = "2100-10-10";
		assertThrows(IllegalArgumentException.class, () -> {
			Validator.validateDate(date1);
		});
		String date2 = LocalDate.now().plusDays(1).toString();
		assertThrows(IllegalArgumentException.class, () -> {
			Validator.validateDate(date2);
		});
	}

	/**
	 * Tests validateDate properly returns and formats a correct date
	 */
	@Test
	public void validatorDateValid() {
		String date = "2020-08-09";
		Date dateResult = Date.valueOf(date);
		assertEquals(Validator.validateDate(date), dateResult);
	}

	/**
	 * Tests validateNumber properly sanitizes out null and empty numbers
	 */
	@Test
	public void validateNumberEmpty() {
		assertEquals(Validator.validateNumber(""), 0);
		assertEquals(Validator.validateNumber(null), 0);
	}

	/**
	 * Tests validateNumber filters out invalid content
	 */
	@Test
	public void validateNumbersInvalidContent() {
		assertThrows(NumberFormatException.class, () -> {
			Validator.validateNumber("hello");
		});
		assertThrows(NumberFormatException.class, () -> {
			Validator.validateNumber("3000000000");
		});
	}

	/**
	 * Tests validateNumber properly validates correct values and converts them to
	 * int
	 */
	@Test
	public void validateNumbersValid() {
		assertEquals(Validator.validateNumber("2000"), 2000);
		assertEquals(Validator.validateNumber("2000hello"), 2000);
		assertEquals(Validator.validateNumber("1h2h32bj5"), 12325);
	}

	/**
	 * tests validateProvenInPark converts all values to their correct boolean value
	 * anything other than "true"/"True" is false
	 */
	@Test
	public void validateProvenInPark() {
		assertEquals(Validator.validateProvenInPark("true"), true);
		assertEquals(Validator.validateProvenInPark("True"), true);
		assertEquals(Validator.validateProvenInPark("false"), false);
		assertEquals(Validator.validateProvenInPark("anything"), false);
	}

	/**
	 * Tests validatePark validates invalid size strings
	 */
	@Test
	public void validateParkInvalidSize() {
		assertThrows(IllegalArgumentException.class, () -> {
			Validator.validateSpecies(null);
			char[] array = new char[260];
			Arrays.fill(array, 'a');
			String longString = new String(array);
			Validator.validateSpecies(longString);
		});
	}

	/**
	 * Tests validatePark validates strings empty of valid characters
	 */
	@Test
	public void validateParkInvalid() {
		assertThrows(IllegalArgumentException.class, () -> {
			Validator.validatePark("202009-09");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			Validator.validatePark("</!@#$%^&*()>1234567890,/;'[]<>?:/");
		});
	}

	/**
	 * Tests validatePark correctly sanitizes input
	 */
	@Test
	public void validateParkValid() {
		assertEquals(Validator.validatePark("20200Mt. 2222Douglas Park"), "Mt. Douglas Park");
		assertEquals(Validator.validatePark("<h3> delete everything </h3>"), "h delete everything h");
	}

	/**
	 * Tests validateSecies validates invalid size strings
	 */
	@Test
	public void validateSpeciesInvalidSize() {
		assertThrows(IllegalArgumentException.class, () -> {
			Validator.validateSpecies(null);
			char[] array = new char[260];
			Arrays.fill(array, 'a');
			String longString = new String(array);
			Validator.validateSpecies(longString);
		});
	}

	/**
	 * Tests validateSpecies validates strings empty of valid characters
	 */
	@Test
	public void validateSpeciesInvalid() {
		assertThrows(IllegalArgumentException.class, () -> {
			Validator.validatePark("202009-09");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			Validator.validatePark("</!@#$%^&*()>1234567890,/;'[]<>?:/");
		});
	}

	/**
	 * Tests validatePark correctly sanitizes input
	 */
	@Test
	public void validateSpeciesValid() {
		assertEquals(Validator.validatePark("20200Mt. 2222Douglas Park"), "Mt. Douglas Park");
		assertEquals(Validator.validatePark("<h3> delete everything </h3>"), "h delete everything h");
	}
}
