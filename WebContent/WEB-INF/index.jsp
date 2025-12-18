<%@ page
	import="simple.model.ParkData, java.util.*, java.time.LocalDate, simple.services.Constants"%>
<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="org.owasp.encoder.Encode"%>

<html>
<head>
<title>Park Species Manager</title>
<link rel="stylesheet" href="styles.css" />
</head>


<body>
	<div>
		<h1>Park Species Manager</h1>
		<h2>All Entries</h2>
		<table class="styled-table" border="1">
			<thead>
				<tr>
					<th>ID</th>
					<th>Date</th>
					<th>Park</th>
					<th>User ID</th>
					<th>Species</th>
					<th>ProvenInPark</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="element" items="${entries}">
					<tr>
						<td>${element.id}</td>
						<td>${element.date}</td>
						<td>${element.park}</td>
						<td>${element.users}</td>
						<td>${element.species}</td>
						<td>${element.provenInPark}</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
		<form action="MainController" method="post">
			<input type="hidden" name="action" value="actionSelectPage" /> Page:
			<input type="number" name="pageNumber"
				value="<%= Encode.forHtml((String) request.getAttribute(Constants.currentPage)) %>"
				min="1" max="${numberOfRows}" /><br />
		</form>
		<hr />
	</div>
	<div class="container">
		<div class="column">
			<h3>Insert New Entry</h3>
			<form action="MainController" method="post">
				<input type="hidden" name="action" value="actionInsert" /> Date: <input
					type="date" name="insertDate" value="${insertDateValue}"
					max="${insertDateMax}" required /><br /> Park: <input type="text"
					maxlength="254" required name="insertPark"
					value="${insertParkValue }" /><br /> User ID: <input
					type="number" name="insertUsers"
					value="${insertUsersValue }
					min=" 0" max="2147483647" /><br />
				Species: <input type="text" maxlength="254" required
					name="insertSpecies" value="${insertSpeciesValue }" /><br />
				Proven in Park: <input type="checkbox" name="insertProvenInPark"
					value="${insertProvenInParkValue }" /><br /> <input type="hidden"
					name="pageNumber" value="${currentPage}" />

				<c:if test="${not empty insertError}">
					<span style="color: red;">${insertError}</span>
				</c:if>
				<input type="submit" value="Insert" />
			</form>
			<h3>Delete Entry by ID</h3>
			<form action="MainController" method="post">
				<input type="hidden" name="action" value="actionDelete" /> ID: <input
					type="number" required name="deleteId" value="${deleteIdValue }" /><br />
				<input type="hidden" name="pageNumber" value="${currentPage}" />
				<c:if test="${not empty deleteError}">
					<span style="color: red;">${deleteError}</span>
				</c:if>
				<input type="submit" value="Delete" />
			</form>

			<h3>Update Proven In Park</h3>
			<form action="MainController" method="post">
				<input type="hidden" name="action" value="actionUpdate" /> Park: <input
					type="text" maxlength="254" required name="updatePark"
					value="${updateParkValue }" /><br /> Species: <input type="text"
					maxlength="254" required name="updateSpecies"
					value="${updateSpeciesValue }" /><br /> New Value: <select
					name="updateProvenInPark">
					<option value="true">True</option>
					<option value="false">False</option>
				</select><br />
				<c:if test="${not empty updateError}">
					<span style="color: red;">${updateError }</span>
				</c:if>
				<input type="hidden" name="pageNumber" value="${currentPage}" /> <input
					type="submit" value="Update" />
			</form>
		</div>
		<div class="column-search">
			<h3>Search By Park</h3>
			<form action="MainController" method="post">
				<input type="hidden" name="action" value="actionSelect" /> Park: <input
					type="text" maxlength="254" required name="selectPark"
					value="${selectParkValue }" required /> <input type="hidden"
					name="pageNumber" value="${currentPage}" />
				<c:if test="${not empty selectParksError}">
					<span style="color: red;">${selectParksError }</span>
				</c:if>
				<input type="submit" value="Select" />
			</form>
			<c:choose>
				<c:when test="${isSearched != true}">
					<br />
				</c:when>
				<c:when test="${empty parkEntries}">
					<h3>Search Results</h3>
						No Entries Found
						<br />
				</c:when>
				<c:otherwise>
					<h3>Search Results</h3>
					<table border="1" class="styled-table">
						<thead>
							<tr>
								<th>Park</th>
								<th>Species</th>
								<th>ProvenInPark</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="element" items="${parkEntries}">
								<tr>
									<td>${element.park}</td>
									<td>${element.species}</td>
									<td>${element.provenInPark}</td>

								</tr>
							</c:forEach>
						</tbody>
					</table>
				</c:otherwise>
			</c:choose>
		</div>
	</div>
</body>
</html>