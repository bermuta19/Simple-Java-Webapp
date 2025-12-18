package simple.model;

import java.sql.Date;

import simple.services.Validator;

public class ParkData {
	private int id;
	private String park;
	private Date date;
	private String species;
	private boolean provenInPark;
	private int users;

	/**
	 * Constructor for ParkData
	 * 
	 * @param id
	 * @param park
	 * @param date
	 * @param species
	 * @param provenInPark
	 * @param users
	 */
	public ParkData(int id, String park, Date date, String species, boolean provenInPark, int users) {

		this.id = id;
		this.park = park;
		this.date = date;
		this.species = species;
		this.provenInPark = provenInPark;
		this.users = users;
	}

	public ParkData(String id, String park, String date, String species, String provenInPark, String users) {
		this.id = Validator.validateNumber(id);
		this.park = Validator.validatePark(park);
		this.date = Validator.validateDate(date);
		this.species = Validator.validateSpecies(species);
		this.provenInPark = Validator.validateProvenInPark(provenInPark);
		this.users = Validator.validateNumber(users);
	}

	/**
	 * Gets the Id
	 * 
	 * @return Id
	 */
	public int getId() {
		return id;
	}

	/**
	 * Gets the Park
	 * 
	 * @return Park
	 */
	public String getPark() {
		return park;
	}

	/**
	 * Gets theDate
	 * 
	 * @return Date
	 */
	public Date getDate() {
		return date;
	}

	/**
	 * Gets the Species
	 * 
	 * @return Species
	 */
	public String getSpecies() {
		return species;
	}

	/**
	 * Gets the ProvenInPark
	 * 
	 * @return ProvenInPark
	 */
	public boolean getProvenInPark() {
		return provenInPark;
	}

	/**
	 * Gets the Users
	 * 
	 * @return Users
	 */
	public int getUsers() {
		return users;
	}

	/**
	 * Sets the Id
	 * 
	 * @param id
	 */
	public void setId(int id) {
		this.id = id;
	}

	/**
	 * Sets the Park
	 * 
	 * @param park
	 */
	public void setPark(String park) {
		this.park = park;
	}

	/**
	 * Sets the Date
	 * 
	 * @param date
	 */
	public void setDate(Date date) {
		this.date = date;
	}

	/**
	 * Sets the Species
	 * 
	 * @param species
	 */
	public void setSpecies(String species) {
		this.species = species;
	}

	/**
	 * Sets the ProveninPark
	 * 
	 * @param provenInPark
	 */
	public void setProvenInPark(boolean provenInPark) {
		this.provenInPark = provenInPark;
	}

	/**
	 * Sets the Users
	 * 
	 * @param users
	 */
	public void setUsers(int users) {
		this.users = users;
	}
}