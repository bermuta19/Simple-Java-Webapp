package simple.controller.Database;

import org.tinylog.Logger;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.util.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import simple.model.ParkData;

import javax.naming.NamingException;



/**Handles all Database operations for the simple webapp connected to the table invasivespeciessightings
 * using a connection to the database from <code>DataConnectionManager</code>
 * @author ncurtis
 *
 */
public class DatabaseManager{
		
	/**
	 * Updates the species in a park to be set to the proveninpark value
	 * @param Park
	 * @param Species
	 * @param proveninpark
	 * @return the number of rows affected by the update
	 * @throws SQLException if database function fails
	 * @throws NamingException if database connection fails
	 */
	public static int UpdateProven(String Park,String Species, boolean proveninpark) throws SQLException, NamingException{
		Connection conn = null;
		PreparedStatement updateStatement  = null;
		//prepare connection and statement
		try{
			conn = DataConnectionManager.getConnection();
			String updateString = "update ncurtis.invasivespeciessightings set ProvenInPark = ? where park = ? and species = ?";
			updateStatement = conn.prepareStatement(updateString);
			updateStatement.setBoolean(1,proveninpark);
			updateStatement.setString(2,Park);
			updateStatement.setString(3,Species);
			int returnValue = updateStatement.executeUpdate();
			DataConnectionManager.closeConnection(conn);
			Logger.debug("UpdateProven updated "+Park+" "+Species);
			return returnValue;
		} finally {
			updateStatement.close();
			DataConnectionManager.closeConnection(conn);
		}
			
	}
	
	
	/**
	 * Updates the species in a park to be set to the proveninpark value
	 * @param Park
	 * @param Species
	 * @param proveninpark
	 * @return the number of rows affected by the update
	 * @throws SQLException if database function fails
	 * @throws NamingException if database connection fails
	 */
	public static int UpdateProven(ParkData park) throws SQLException, NamingException{
		Connection conn = null;
		PreparedStatement updateStatement  = null;
		//prepare connection and statement
		try{
			conn = DataConnectionManager.getConnection();
			String updateString = "update ncurtis.invasivespeciessightings set ProvenInPark = ? where park = ? and species = ?";
			updateStatement = conn.prepareStatement(updateString);
			updateStatement.setBoolean(1,park.getProvenInPark());
			updateStatement.setString(2,park.getPark());
			updateStatement.setString(3,park.getSpecies());
			int returnValue = updateStatement.executeUpdate();
			DataConnectionManager.closeConnection(conn);
			Logger.debug("UpdateProven updated "+park.getPark()+" "+park.getSpecies());
			return returnValue;
		} finally {
			updateStatement.close();
			DataConnectionManager.closeConnection(conn);
		}
			
	}

	
	
	/**
	 * Inserts the given parameters into the database
	 * @param park
	 * @param date
	 * @param species
	 * @param proveninpark
	 * @param users
	 * @return the number of rows inserted
	 * @throws IllegalArgumentException
	 * @throws SQLException if database function fails
	 * @throws NamingException if database connection fails
	 */
	public static int InsertData(String park,Date date, String species, boolean proveninpark , int users) throws IllegalArgumentException, SQLException, NamingException{
		Connection conn = null;
		PreparedStatement insertStatement  = null;
		//prepare connection and statement
		try{
			//prepare connection and statement
			conn = DataConnectionManager.getConnection();
			String insertString = "insert into ncurtis.invasivespeciessightings (park, date, species, proveninpark, users) values (?,?,?,?,?)";
			insertStatement = conn.prepareStatement(insertString);
			insertStatement.setString(1, park);
			insertStatement.setDate(2,date);
			insertStatement.setString(3,species);
			insertStatement.setBoolean(4, proveninpark);
			insertStatement.setInt(5,users);
			//update all park sightings proveninpark, if species is proven in park.
			if(proveninpark == true) {
				DatabaseManager.UpdateProven(park,species,true);
			}
			//run statement and return
			int rows = insertStatement.executeUpdate();
			DataConnectionManager.closeConnection(conn);
			Logger.debug("InsertData inserted " + rows + " rows");
			return rows;
		} finally {
			insertStatement.close();
			DataConnectionManager.closeConnection(conn);
		}
	}
	
	/**
	 * Inserts the given parameters into the database
	 * @param park
	 * @param date
	 * @param species
	 * @param proveninpark
	 * @param users
	 * @return the number of rows inserted
	 * @throws IllegalArgumentException
	 * @throws SQLException if database function fails
	 * @throws NamingException if database connection fails
	 */
	public static int InsertData(ParkData park) throws IllegalArgumentException, SQLException, NamingException{
		Connection conn = null;
		PreparedStatement insertStatement  = null;
		//prepare connection and statement
		try{
			//prepare connection and statement
			conn = DataConnectionManager.getConnection();
			String insertString = "insert into ncurtis.invasivespeciessightings (park, date, species, proveninpark, users) values (?,?,?,?,?)";
			insertStatement = conn.prepareStatement(insertString);
			insertStatement.setString(1, park.getPark());
			insertStatement.setDate(2,park.getDate());
			insertStatement.setString(3,park.getSpecies());
			insertStatement.setBoolean(4, park.getProvenInPark());
			insertStatement.setInt(5,park.getUsers());
			//update all park sightings proveninpark, if species is proven in park.
			if(park.getProvenInPark() == true) {
				DatabaseManager.UpdateProven(park.getPark(),park.getSpecies(),true);
			}
			//run statement and return
			int rows = insertStatement.executeUpdate();
			DataConnectionManager.closeConnection(conn);
			Logger.debug("InsertData inserted " + rows + " rows");
			return rows;
		} finally {
			insertStatement.close();
			DataConnectionManager.closeConnection(conn);
		}
	}
	
	
	
	/**
	 * Given an entry id the row is removed from the database
	 * @param entry
	 * @return number of rows affected
	 * @throws SQLException if database function fails
	 * @throws NamingException if database connection fails
	 */
	public static int RemoveEntry(ParkData park) throws SQLException, NamingException {
		Connection conn = null;
		PreparedStatement removeStatement = null;
		//prepare connection and statement
		try{
			conn = DataConnectionManager.getConnection();
			String removeString = "delete from ncurtis.invasivespeciessightings where id = ?";
			removeStatement = conn.prepareStatement(removeString);
			removeStatement.setInt(1, park.getId());
			//run statement and return
			int returnValue = removeStatement.executeUpdate();
			
			Logger.debug("Entry Removed");
			return returnValue;
		} finally {
			removeStatement.close();
			DataConnectionManager.closeConnection(conn);
			
		}
		
		
	}
	
	/**
	 * Given an entry id the row is removed from the database
	 * @param entry
	 * @return number of rows affected
	 * @throws SQLException if database function fails
	 * @throws NamingException if database connection fails
	 */
	public static int RemoveEntry(int id) throws SQLException, NamingException {
		Connection conn = null;
		PreparedStatement removeStatement = null;
		//prepare connection and statement
		try{
			conn = DataConnectionManager.getConnection();
			String removeString = "delete from ncurtis.invasivespeciessightings where id = ?";
			removeStatement = conn.prepareStatement(removeString);
			removeStatement.setInt(1, id);
			//run statement and return
			int returnValue = removeStatement.executeUpdate();
			
			Logger.debug("Entry Removed");
			return returnValue;
		} finally {
			removeStatement.close();
			DataConnectionManager.closeConnection(conn);
			
		}
		
		
	}
	
	
	/**
	 * Searches database for all sighted species in a park
	 * @param Park
	 * @return returns all sighted species in a park
	 * @throws SQLException if database function fails
	 * @throws NamingException if database connection fails
	 */
	public static ArrayList<ParkData> SelectParksSpecies(String Park) throws SQLException, NamingException {
		Connection conn = null;
		PreparedStatement selectStatement = null;
		//prepare connection and statement
		try{
			//prepare connection and statement
			conn = DataConnectionManager.getConnection();
			String selectString = "select distinct on (species) park, Species, proveninpark FROM ncurtis.invasivespeciessightings  where park = ? ORDER BY species";
			selectStatement = conn.prepareStatement(selectString);
			selectStatement.setString(1,Park);
			//run statement and process return
			ResultSet resultSet = selectStatement.executeQuery();
			ArrayList<ParkData> results = new ArrayList<ParkData>(10);
			int i = 0;
			while(resultSet.next()) {
				ParkData entry = new ParkData(-1,resultSet.getString(1),null,resultSet.getString(2),resultSet.getBoolean(3),-1);
				results.add(entry);
				i++;
			}
			Logger.debug("Select Species selects from "+ Park);
			return results;
		} finally {
			selectStatement.close();
			DataConnectionManager.closeConnection(conn);
			
		}
	}
	
	/**
	 * Searches database for all sighted species in a park
	 * @param Park
	 * @return returns all sighted species in a park
	 * @throws SQLException if database function fails
	 * @throws NamingException if database connection fails
	 */
	public static ArrayList<ParkData> SelectParksSpecies(ParkData park) throws SQLException, NamingException {
		Connection conn = null;
		PreparedStatement selectStatement = null;
		//prepare connection and statement
		try{
			//prepare connection and statement
			conn = DataConnectionManager.getConnection();
			String selectString = "select distinct on (species) park, Species, proveninpark FROM ncurtis.invasivespeciessightings  where park = ? ORDER BY species";
			selectStatement = conn.prepareStatement(selectString);
			selectStatement.setString(1,park.getPark());
			//run statement and process return
			ResultSet resultSet = selectStatement.executeQuery();
			ArrayList<ParkData> results = new ArrayList<ParkData>(10);
			int i = 0;
			while(resultSet.next()) {
				ParkData entry = new ParkData(-1,resultSet.getString(1),null,resultSet.getString(2),resultSet.getBoolean(3),-1);
				results.add(entry);
				i++;
			}
			Logger.debug("Select Species selects from "+ park.getPark());
			return results;
		} finally {
			selectStatement.close();
			DataConnectionManager.closeConnection(conn);
			
		}
	}
	
	
	
	/**
	 * Returns a 10 row section of the database depending on page offset chosen
	 * @param Offset
	 * @return a 10 row page of elements from the table
	 * @throws SQLException if database function fails
	 * @throws NamingException if database connection fails
	 */
	public static ArrayList<ParkData> SelectAll(int PageOffset) throws SQLException, NamingException {
		return SelectAllOperator(PageOffset*10);
	}
	
	
	/**
	 * Returns the first 10 row section of the database from the start
	 * @return the first 10 row page from the table
	 * @throws SQLException if database function fails
	 * @throws NamingException if database connection fails
	 */
	public static ArrayList<ParkData> SelectAll() throws SQLException, NamingException {
		return SelectAllOperator(0);
	}
	
	
	
	/**
	 * Helper function of database to return selected page
	 * @param PageOffset
	 * @return selected 10 row page form database
	 * @throws SQLException if database function fails
	 * @throws NamingException if database connection fails
	 */
	private static ArrayList<ParkData> SelectAllOperator(int PageOffset) throws SQLException, NamingException {
		Connection conn = null;
		PreparedStatement selectAllStatement = null;
		//prepare connection and statement
		try{	
		//prepare connection and statement
			conn = DataConnectionManager.getConnection();
			String selectAllString = "select * FROM ncurtis.invasivespeciessightings ORDER BY id limit 10 offset ?";
			selectAllStatement = conn.prepareStatement(selectAllString);
			selectAllStatement.setInt(1,PageOffset);
			//run statement and process return
			ResultSet resultSet = selectAllStatement.executeQuery();
			ArrayList<ParkData> results = new ArrayList<ParkData>(10);
			while(resultSet.next()) {
				ParkData entry = new ParkData(resultSet.getInt(1),resultSet.getString(2),resultSet.getDate(3),resultSet.getString(4),resultSet.getBoolean(5),resultSet.getInt(6));
				results.add(entry);
			}
			Logger.debug("Select Parks Species Returns page "+ PageOffset);
			return results;
		} finally {
			selectAllStatement.close();
			DataConnectionManager.closeConnection(conn);
			
		}
	}
	
	
	
	/**
	 * Function to count the number of rows in the database
	 * @return number of rows in database
	 * @throws NamingException
	 * @throws SQLException
	 */
	public static int countRows() throws NamingException, SQLException {
		//prepare connection and statement
		Connection conn = DataConnectionManager.getConnection();
		String countRowsString = "select count(*) from ncurtis.invasivespeciessightings";
		PreparedStatement countRowsStatement = conn.prepareStatement(countRowsString);
		ResultSet resultSet = countRowsStatement.executeQuery();
		int resultRows = 0;
		while(resultSet.next()) {
			resultRows = resultSet.getInt(1);
		}
		
		DataConnectionManager.closeConnection(conn);
		if(resultRows < 0) {
			resultRows = 0;
		}
		Logger.debug("countRows found "+resultRows+" rows");
		return resultRows;
	}
	
}

