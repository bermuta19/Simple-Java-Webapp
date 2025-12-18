package simple.services;

import java.sql.Date;
import org.tinylog.Logger;
import java.time.LocalDate;

/**
 * Homemade aggressive sanitizer to parse Strings and keep non dangerous
 * characters only
 * 
 * @author ncurtis
 *
 */
public class Validator {

	/**
	 * Takes a date as String and determines if its a valid date and is not in the
	 * future and then converts it to a Date format
	 * 
	 * @param date
	 * @return Sanitized Date
	 * @throws IllegalArgumentException if date is null, empty, date is in the
	 *                                  future or date parsing fails
	 */
	public static Date validateDate(String date) throws IllegalArgumentException {
		Date returnDate;
		if (date == null || date.isEmpty()) {
			Logger.debug("validateDate date is null");
			throw new IllegalArgumentException("Date is invalid value");
		}
		try {
			returnDate = Date.valueOf(date);
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("Date is invalid value");
		}

		if (Date.valueOf(date).after(Date.valueOf(LocalDate.now()))) {
			throw new IllegalArgumentException("Date cannot be set to the future");
		}
		return returnDate;
	}

	/**
	 * Takes a boolean as string and converts it into a boolean
	 * 
	 * @param provenInPark
	 * @return Sanitized ProvenInPark
	 */
	public static boolean validateProvenInPark(String provenInPark) {
		return Boolean.parseBoolean(provenInPark);

	}

	/**
	 * takes a String and sanitizes all non number characters and returns it in Int
	 * format
	 * 
	 * @param number
	 * @return Sanitized Number
	 * @throws NumberFormatException if integer parsing fails
	 */
	public static int validateNumber(String number) throws NumberFormatException {
		int returnValue;
		if (number == null || number.isEmpty()) {
			returnValue = 0;
		} else {
			String digits = number.replaceAll("[^0-9]", "");
			try {
				returnValue = Integer.parseInt(digits);
			} catch (NumberFormatException e) {
				throw new NumberFormatException("User ID does not contain valid values");
			}
		}
		return returnValue;
	}

	/**
	 * takes a park String and sanitizes all non letter, period, and space
	 * characters
	 * 
	 * @see validateText
	 * @param text
	 * @return Sanitized Park
	 * @throws IllegalArgumentException if input is null, length >255, or when
	 *                                  sanitized string is empty
	 */
	public static String validatePark(String text) throws IllegalArgumentException {
		String returnString;
		try {
			returnString = Validator.validateText(text);
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("Input string park is invalid");
		}
		return returnString;
	}

	/**
	 * takes a park String and sanitizes all non letter, period, and space
	 * characters
	 * 
	 * @param text
	 * @return Sanitized Species
	 * @throws IllegalArgumentException if input is null, length >255, or when
	 *                                  sanitized string is empty
	 */
	public static String validateSpecies(String text) throws IllegalArgumentException {
		String returnString;
		try {
			returnString = Validator.validateText(text);
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("Input string species is invalid");
		}
		return returnString;
	}

	/**
	 * helper function which contains logic for validateSpecies and validatePark
	 * 
	 * @see validateText
	 * @param text
	 * @return Sanitized Text
	 * @throws IllegalArgumentException if input is null, length >255, or when
	 *                                  sanitized string is empty
	 */
	private static String validateText(String text) throws IllegalArgumentException {
		if (text == null || text.length() > 255) {
			Logger.debug("validateText input is invalid");
			throw new IllegalArgumentException("input string is invalid");
		}
		String returnString = text.replaceAll("[^a-zA-Z. ]", "");
		Logger.debug(returnString);
		if (returnString.isEmpty()) {

			throw new IllegalArgumentException("input string is invalid");
		}
		return returnString;
	}

}
