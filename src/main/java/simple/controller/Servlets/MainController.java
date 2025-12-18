package simple.controller.Servlets;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

import javax.naming.NamingException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.owasp.encoder.Encode;
import org.tinylog.Logger;

import simple.controller.Database.DatabaseManager;
import simple.model.ParkData;
import simple.services.Validator;
import simple.services.Constants;

/**
 * Main servlet of simple web app. contains doPost which handles all forms and
 * contains all logic and functions to setParameters in the webpage contains
 * doGet which handles page setup from initialization
 * 
 * @author ncurtis
 *
 */
public class MainController extends HttpServlet {

	/**
	 * do Post method called by inputting forms on the jsp handles all content
	 * updates of jsp page
	 *
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// set attributes from null to empty for encoding
		setAttributesEmpty(request);
		String action = request.getParameter(Constants.action);
		try {

			// call function related to each form
			switch (action) {
			case Constants.actionInsert:
				this.insert(request);
				break;

			case Constants.actionDelete:
				this.delete(request);
				break;

			case Constants.actionUpdate:
				this.update(request);
				break;

			case Constants.actionSelect:
				this.selectParks(request);
				break;

			case Constants.actionSelectPage:
				break;

			default:
				throw new IllegalAccessException("invalid action");
			}
			// after each operation update table and page numbers with potentially updated
			// entries
			this.selectAllParksPage(request);
			this.setTableRowsMax(request);
			// handle fatal errors
		} catch (SQLException e) {
			Logger.debug(e);
			request.setAttribute(Constants.error, Constants.databaseErrorMessage);
			request.getRequestDispatcher(Constants.errorRedirect).forward(request, response);
		} catch (NamingException e) {
			Logger.debug(e);
			request.setAttribute(Constants.error, Constants.databaseErrorMessage);
			request.getRequestDispatcher(Constants.errorRedirect).forward(request, response);
		} catch (IllegalAccessException e) {
			Logger.debug(e);
			request.setAttribute(Constants.error, Constants.databaseErrorMessage);
			request.getRequestDispatcher(Constants.errorRedirect).forward(request, response);
		}

		// forward updated request back to user
		request.getRequestDispatcher(Constants.redirectPathName).forward(request, response);

	}

	/**
	 * initial setup of page when first loaded sets starting attributes and forwards
	 * to user
	 */
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			setAttributesEmpty(request);
			request.setAttribute(Constants.insertDateMax, LocalDate.now().toString());
			request.setAttribute(Constants.insertProvenInPark, request.getParameter("true"));
			request.setAttribute(Constants.entries, DatabaseManager.SelectAll());
			this.setTableRowsMax(request);
			request.setAttribute(Constants.currentPage, "1");
		} catch (SQLException e) {
			Logger.debug(e);
			request.setAttribute(Constants.error, Constants.databaseErrorMessage);
			request.getRequestDispatcher(Constants.errorRedirect).forward(request, response);
		} catch (NamingException e) {
			Logger.debug(e);
			request.setAttribute(Constants.error, Constants.databaseErrorMessage);
			request.getRequestDispatcher(Constants.errorRedirect).forward(request, response);
		}

		request.getRequestDispatcher(Constants.redirectPathName).forward(request, response);

	}

	/**
	 * attributes which if not set to a value must be empty are set here
	 * 
	 * @param request
	 */
	private void setAttributesEmpty(HttpServletRequest request) {
		request.setAttribute(Constants.insertDateValue, Encode.forHtml(LocalDate.now().toString()));
		request.setAttribute(Constants.insertParkValue, Encode.forHtml(""));
		request.setAttribute(Constants.insertSpeciesValue, Encode.forHtml(""));
		request.setAttribute(Constants.updateParkValue, Encode.forHtml(""));
		request.setAttribute(Constants.updateSpeciesValue, Encode.forHtml(""));
		request.setAttribute(Constants.selectParkValue, Encode.forHtml(""));
	}

	/**
	 * helper function to determine which page is maximum depending on number of
	 * rows of database
	 * 
	 * @param request
	 * @throws NamingException
	 * @throws SQLException
	 */
	private void setTableRowsMax(HttpServletRequest request) throws NamingException, SQLException {
		// turn number of rows into 10 element pages and set attribute
		double result = (float) DatabaseManager.countRows() / 10;
		result = Math.ceil(result);
		request.setAttribute(Constants.numberOfRows, result);

	}

	/**
	 * called by insert new entry form. takes parameters and inserts them into the
	 * database
	 * 
	 * @param request
	 * @throws NumberFormatException
	 * @throws IllegalArgumentException
	 * @throws SQLException
	 * @throws NamingException
	 */
	public void insert(HttpServletRequest request)
			throws NumberFormatException, IllegalArgumentException, SQLException, NamingException {
		try {

			ParkData park = new ParkData(null, request.getParameter(Constants.insertPark),
					request.getParameter(Constants.insertDate), request.getParameter(Constants.insertSpecies),
					request.getParameter(Constants.insertProvenInPark), request.getParameter(Constants.insertUsers));

			// insert row into table
			Logger.debug("insert data request " + park.getPark() + park.getDate() + park.getSpecies()
					+ park.getProvenInPark() + park.getUsers());
			DatabaseManager.InsertData(park);

		} catch (NumberFormatException e) {
			insertReturnValue(request);
			Logger.debug(e.getMessage());
			request.setAttribute(Constants.insertError, Encode.forHtml(e.getMessage()));
			// user id failed
		} catch (IllegalArgumentException e) {
			insertReturnValue(request);
			Logger.debug(e.getMessage());
			request.setAttribute(Constants.insertError, Encode.forHtml(e.getMessage()));
			// thrown if format is not correct
		}

	}

	public void insertReturnValue(HttpServletRequest request) {
		// set values back to input fields in case fields are invalid
		request.setAttribute(Constants.insertDateValue,
				Encode.forHtml((String) request.getParameter(Constants.insertDate)));
		request.setAttribute(Constants.insertParkValue,
				Encode.forHtml((String) request.getParameter(Constants.insertPark)));
		request.setAttribute(Constants.insertUsersValue,
				Encode.forHtml((String) request.getParameter(Constants.insertUsers)));
		request.setAttribute(Constants.insertSpeciesValue,
				Encode.forHtml((String) request.getParameter(Constants.insertSpecies)));
		request.setAttribute(Constants.insertProvenInParkValue,
				Encode.forHtml((String) request.getParameter(Constants.insertProvenInPark)));
	}

	/**
	 * delete row in table using id
	 * 
	 * @param request
	 * @throws NumberFormatException
	 * @throws SQLException
	 * @throws NamingException
	 */
	public void delete(HttpServletRequest request) throws NumberFormatException, SQLException, NamingException {
		try {

			// validate/sanitize content for deletion
			ParkData park = new ParkData(request.getParameter(Constants.deleteId), "updateTemp", "2000-01-01",
					"updateTemp", "false", "0");

			// delete rows from table
			int rowsAffected = DatabaseManager.RemoveEntry(park);
			// set values back to input fields in case fields are invalid
			request.setAttribute(Constants.deleteIdValue,
					Encode.forHtml((String) request.getParameter(Constants.deleteId)));
		} catch (NumberFormatException e) {
			Logger.debug(e.getMessage());
			request.setAttribute(Constants.deleteError, Encode.forHtml(e.getMessage()));
			// validator if the string does not contain a parsable integer.
		} catch (IllegalArgumentException e) {
			Logger.debug(e.getMessage());
			request.setAttribute(Constants.deleteError, Encode.forHtml(e.getMessage()));
			// validator string is null or empty
		}
	}

	/*
	 * update proveninpark on rows in table with input of park and species
	 * 
	 * @param request
	 * 
	 * @throws SQLException
	 * 
	 * @throws NamingException
	 */
	public void update(HttpServletRequest request) throws SQLException, NamingException {
		try {

			ParkData park = new ParkData("0", request.getParameter(Constants.updatePark), "2000-01-01",
					request.getParameter(Constants.updateSpecies), "false", "0");
			// update rows in table
			DatabaseManager.UpdateProven(park);
		} catch (IllegalArgumentException e) {
			Logger.debug(e.getMessage());
			request.setAttribute(Constants.updateError, Encode.forHtml(e.getMessage()));
			// park validation failed
		} finally {
			// set values back to input fields in case fields are invalid
			request.setAttribute(Constants.updateParkValue,
					Encode.forHtml((String) request.getParameter(Constants.updatePark)));
			request.setAttribute(Constants.updateSpeciesValue,
					Encode.forHtml((String) request.getParameter(Constants.updateSpecies)));
		}
	}

	/**
	 * select parks using inputted park and show on jsp through set attributes
	 * 
	 * @param request
	 * @throws SQLException
	 * @throws NamingException
	 */
	public void selectParks(HttpServletRequest request) throws SQLException, NamingException {
		try {
			// validate/sanitize content for selection
			ParkData park = new ParkData("0", request.getParameter(Constants.selectPark), "2000-01-01", "selectTemp",
					"false", "0");

			// get matching rows and set attributes for jsp to access rows
			ArrayList<ParkData> parks = DatabaseManager.SelectParksSpecies(park);
			request.setAttribute(Constants.parkEntries, parks);
			request.setAttribute(Constants.isSearched, true);
		} catch (IllegalArgumentException e) {
			Logger.debug(e.getMessage());
			request.setAttribute(Constants.selectParksError, Encode.forHtml(e.getMessage()));
			// park input is invalid
		} finally {
			// set values back to input fields in case fields are invalid
			request.setAttribute(Constants.selectParkValue,
					Encode.forHtml((String) request.getParameter(Constants.selectPark)));

		}

	}

	/**
	 * select a 10 element page of results from the table and show on jsp through
	 * set attributes
	 * 
	 * @param request
	 * @throws NumberFormatException
	 * @throws SQLException
	 * @throws NamingException
	 */
	public void selectAllParksPage(HttpServletRequest request)
			throws NumberFormatException, SQLException, NamingException {
		// set values back to input fields in case fields are invalid
		request.setAttribute(Constants.currentPage, request.getParameter(Constants.pageNumber));

		// validate/sanitize content for selecting all
		int pageNumberOffset = Validator.validateNumber(request.getParameter(Constants.pageNumber));
		pageNumberOffset -= 1;
		// get matching rows and set attributes for jsp to access rows
		request.setAttribute(Constants.entries, DatabaseManager.SelectAll(pageNumberOffset));

	}

}