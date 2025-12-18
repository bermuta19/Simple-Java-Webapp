package simple.controller.Servlets;

import org.tinylog.Logger;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.sql.Date;

import simple.controller.Database.DatabaseManager;
import simple.model.ParkData;

import javax.servlet.http.HttpServletResponse;
import javax.naming.NamingException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import org.mockito.MockedStatic;

import java.sql.SQLException;
import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.fail;

import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;

import java.util.ArrayList;

/**
 * tests all functionality of MainController using mocks each function tested
 * runs independently from other functions being tested
 * 
 * @author ncurtis
 *
 */
@ExtendWith(MockitoExtension.class)
public class MainControllerTest {

	@Mock
	private static HttpServletRequest request;
	@Mock
	private static HttpServletResponse response;
	@Mock
	private static RequestDispatcher rdispatcher;
	@Spy
	private MainController mainControllerMock;

	/**
	 * initializes the mocks for the test
	 */
	@BeforeAll
	public static void init() {
		request = mock(HttpServletRequest.class);
		response = mock(HttpServletResponse.class);
		rdispatcher = mock(RequestDispatcher.class);

	}

	/**
	 * initializes the mock to override any forward calls and allow verification
	 * they are called
	 */
	@BeforeEach
	public void initEach() {
		lenient().when(request.getRequestDispatcher(any(String.class))).thenReturn(rdispatcher);
		try {
			lenient().doNothing().when(rdispatcher).forward(any(HttpServletRequest.class),
					any(HttpServletResponse.class));
		} catch (ServletException e) {
			Logger.debug(e);
			fail();
		} catch (IOException e) {
			Logger.debug(e);
			fail();
		}
	}

	/**
	 * doPost tester which tests each case of form input to test which functions are
	 * call using mocked function calls
	 * 
	 * @param element
	 */
	@ParameterizedTest
	@ValueSource(strings = { "insert", "delete", "update", "select" })
	public void doPost(String element) {
		// make mocked database connection to DatabaseManager
		try (MockedStatic<DatabaseManager> DBManagerMocked = Mockito.mockStatic(DatabaseManager.class)) {
			DBManagerMocked.when(() -> DatabaseManager.countRows()).thenReturn(10);
			// setup mock to check the action associated to each element is ran
			callElement(element);
			// setup for each action doPost does independently of element action
			doNothing().when(mainControllerMock).selectAllParksPage(any(HttpServletRequest.class));
			when(request.getParameter("action")).thenReturn(element);

			// call doPost
			mainControllerMock.doPost(request, response);

			// verify actions are ran
			this.verifySetAttributesEmpty();

			// verify action associated to each element has been called
			verifyElement(element);

			// verify actions are ran
			DBManagerMocked.verify(() -> DatabaseManager.countRows());
			verify(rdispatcher).forward(any(HttpServletRequest.class), any(HttpServletResponse.class));

		} catch (NumberFormatException e) {
			Logger.debug(e);
			fail();
		} catch (IllegalArgumentException e) {
			Logger.debug(e);
			fail();
		} catch (SQLException e) {
			Logger.debug(e);
			fail();
		} catch (NamingException e) {
			Logger.debug(e);
			fail();
		} catch (ServletException e) {
			Logger.debug(e);
			fail();
		} catch (IOException e) {
			Logger.debug(e);
			fail();
		}

	}

	/**
	 * helper function to prepare each element for running for testing
	 * 
	 * @param action
	 * @throws NumberFormatException
	 * @throws IllegalArgumentException
	 * @throws SQLException
	 * @throws NamingException
	 */
	private void callElement(String action)
			throws NumberFormatException, IllegalArgumentException, SQLException, NamingException {
		switch (action) {
		case "insert":
			doNothing().when(mainControllerMock).insert(any(HttpServletRequest.class));
			break;
		case "delete":
			doNothing().when(mainControllerMock).delete(any(HttpServletRequest.class));
			break;
		case "update":
			doNothing().when(mainControllerMock).update(any(HttpServletRequest.class));
			break;
		case "select":
			doNothing().when(mainControllerMock).selectParks(any(HttpServletRequest.class));
			break;

		}
	}

	/**
	 * helper function to verify each element is ran in each case of testing
	 * 
	 * @param action
	 * @throws NumberFormatException
	 * @throws SQLException
	 * @throws NamingException
	 */
	private void verifyElement(String action) throws NumberFormatException, SQLException, NamingException {

		switch (action) {
		case "insert":
			verify(mainControllerMock).insert(any(HttpServletRequest.class));
			break;
		case "delete":
			verify(mainControllerMock).delete(any(HttpServletRequest.class));
			break;
		case "update":
			verify(mainControllerMock).update(any(HttpServletRequest.class));
			break;
		case "select":
			verify(mainControllerMock).selectParks(any(HttpServletRequest.class));
			break;

		}

	}

	/**
	 * helper function to verify that initial attributes are set to empty
	 */
	private void verifySetAttributesEmpty() {
		verify(request).setAttribute("insertdate", LocalDate.now().toString());
		verify(request).setAttribute("insertpark", "");
		verify(request).setAttribute("insertspecies", "");
		verify(request).setAttribute("updateparkvalue", "");
		verify(request).setAttribute("updatespeciesvalue", "");
		verify(request).setAttribute("selectparkvalue", "");
	}

	/**
	 * tests insert functionality using mocks
	 * @throws IllegalArgumentException
	 * @throws NamingException
	 */
	@Test
	public void insert() throws IllegalArgumentException, NamingException {
		//setup mocks and data
		when(request.getParameter("date")).thenReturn("2020-08-06");
		when(request.getParameter("park")).thenReturn("Mt. Douglas Park");
		when(request.getParameter("users")).thenReturn("5");
		when(request.getParameter("species")).thenReturn("Bug");
		when(request.getParameter("proveninpark")).thenReturn("true");
		
		//make mocked database connection to DatabaseManager
		try(MockedStatic<DatabaseManager> DBManagerMocked = Mockito.mockStatic(DatabaseManager.class)){
			DBManagerMocked.when(() -> DatabaseManager.InsertData("Mt. Douglas Park", Date.valueOf("2020-08-06"), "Bug", true, 5)).thenReturn(1);
			
			//setup and run selectParks
			MainController mainController = new MainController();
			mainController.insert(request);
			
			//verify database operation ran
			DBManagerMocked.verify(() -> DatabaseManager.InsertData("Mt. Douglas Park", Date.valueOf("2020-08-06"), "Bug", true, 5));
			
		} catch(SQLException e) {
			Logger.debug(e);
			fail();
		}
	}

	/**
	 * tests delete functionality using mocks
	 * 
	 * @throws NamingException
	 */
	@Test
	public void delete() throws NamingException {
		// setup mocks and data
		String idValue = "200";
		int idValueInt = 200;
		when(request.getParameter("deleteid")).thenReturn(idValue);

		// make mocked database connection to DatabaseManager
		try (MockedStatic<DatabaseManager> DBManagerMocked = Mockito.mockStatic(DatabaseManager.class)) {
			DBManagerMocked.when(() -> DatabaseManager.RemoveEntry(idValueInt)).thenReturn(1);

			// setup and run selectParks
			MainController mainController = new MainController();
			mainController.delete(request);

			// verify database operation ran
			DBManagerMocked.verify(() -> DatabaseManager.RemoveEntry(idValueInt));
		} catch (SQLException e) {
			Logger.debug(e);
			fail();
		}

		// verify attributes are set
		verify(request).setAttribute("deleteidvalue", idValue);
	}

	/**
	 * tests update functionality using mocks
	 * 
	 * @throws NamingException
	 */
	@Test
	public void update() throws NamingException {
		// setup mocks and data
		String parkName = "Mt. Tolmie";
		String speciesName = "Scotch Broom";
		when(request.getParameter("updatepark")).thenReturn(parkName);
		when(request.getParameter("updatespecies")).thenReturn(speciesName);
		when(request.getParameter("proveninpark")).thenReturn("true");

		// make mocked database connection to DatabaseManager
		try (MockedStatic<DatabaseManager> DBManagerMocked = Mockito.mockStatic(DatabaseManager.class)) {
			DBManagerMocked.when(() -> DatabaseManager.UpdateProven(parkName, speciesName, true)).thenReturn(1);

			// setup and run selectParks
			MainController mainController = new MainController();
			mainController.update(request);

			// verify database operation ran
			DBManagerMocked.verify(() -> DatabaseManager.UpdateProven(parkName, speciesName, true));
		} catch (SQLException e) {
			Logger.debug(e);
			fail();
		}

		// verify attributes are set
		verify(request).setAttribute("updateparkvalue", parkName);
		verify(request).setAttribute("updatespeciesvalue", speciesName);
	}

	/**
	 * tests selectParks functionality using mocks
	 * 
	 * @throws NamingException
	 */
	@Test
	public void selectParks() throws NamingException {
		// setup mocks and data
		String parkName = "Mt. Tolmie";
		when(request.getParameter("selectpark")).thenReturn(parkName);
		ParkData park = new ParkData(300, parkName, Date.valueOf("2020-08-06"), "Bug", true, 5);
		ArrayList<ParkData> parks = new ArrayList<ParkData>(10);
		parks.add(park);

		// make mocked database connection to DatabaseManager
		try (MockedStatic<DatabaseManager> DBManagerMocked = Mockito.mockStatic(DatabaseManager.class)) {
			DBManagerMocked.when(() -> DatabaseManager.SelectParksSpecies(parkName)).thenReturn(parks);

			// setup and run selectParks
			MainController mainController = new MainController();
			mainController.selectParks(request);

			// verify database operation ran
			DBManagerMocked.verify(() -> DatabaseManager.SelectParksSpecies(parkName));
		} catch (SQLException e) {
			Logger.debug(e);
			fail();
		}

		// verify attributes are set
		verify(request).setAttribute("parkentries", parks);
		verify(request).setAttribute("issearched", true);
	}

	/**
	 * tests selectAllParks functionality using mocks
	 * @throws NamingException
	 */
	@Test
	public void selectAllParks() throws NamingException {
		//setup mocks and data
		when(request.getParameter("pagenumber")).thenReturn("1");
		ParkData park = new ParkData(300,"Mt. Douglas Park", Date.valueOf("2020-08-06"), "Bug", true, 5);
		ArrayList<ParkData> parks = new ArrayList<ParkData>(10);
		parks.add(park);
		
		//make mocked database connection to DatabaseManager
		try(MockedStatic<DatabaseManager> DBManagerMocked = Mockito.mockStatic(DatabaseManager.class)){
			DBManagerMocked.when(() -> DatabaseManager.SelectAll(0)).thenReturn(parks);
			
			//setup and run selectAllParks
			MainController mainController = new MainController();
			mainController.selectAllParksPage(request );
			
			//verify database operation ran
			DBManagerMocked.verify(() -> DatabaseManager.SelectAll(0));
		} catch(SQLException e) {
			Logger.debug(e);
			fail();
		} 
		
		//verify attributes are set
		verify(request).setAttribute("currentpage", "1");
		verify(request).setAttribute("entries", parks);
	
		
	}

}
