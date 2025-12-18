<%@ page import = "simple.model.ParkData, java.util.*, java.time.LocalDate"%>
<%@ page contentType="text/html; charset=UTF-8" language = "java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="org.owasp.encoder.Encode" %>

<html>
<head>
    <title>Park Species Manager</title>
     <link rel="stylesheet" href="styles.css" />
</head>


<body>
	<div>
		<h1>Park Species Manager</h1>
			<h2>All Entries</h2>
			<table class ="styled-table" border="1" >
				<thead>
					<tr><th>ID</th><th>Date</th><th>Park</th><th>User ID</th><th>Species</th><th>ProvenInPark</th></tr>
				</thead>
				<tbody>
					<c:forEach var="element" items="${entries}">
					    <tr>
					        <td>${element.id}</td><td>${element.date}</td><td>${element.park}</td><td>${element.users}</td><td>${element.species}</td><td>${element.provenInPark}</td>
					    </tr>               
					</c:forEach>
				</tbody>
			</table>
			<form action = "MainController" method ="post">
				<input type = "hidden" name = "action" value = "selectpage"/>
				Page: <input type = "number" name="pagenumber" value = "${currentpage}"min = "1" max = "${numberofrows}"/><br/>
			</form>
			<hr/>
	</div>
	<div class="container">
		<div class="column">
			<h3>Insert New Entry</h3>
			<form action="MainController" method = "post">
				<input type = "hidden" name = "action" value = "insert"/>
				Date: <input type = "date" name="date" 
				value = "<%= Encode.forHtml((String) request.getAttribute("insertdate")) %>"
				 max = "<%= Encode.forHtml((String) request.getAttribute("insertdatemax")) %>" 
				 required/><br/>
				Park: <input type = "text" maxlength = "254" required name="park" value = "<%= Encode.forHtml((String) request.getAttribute("insertpark")) %>"/><br/>
				User ID: <input type = "number" name="users" value = "<%= Encode.forHtml((String) request.getAttribute("insertusers")) %>"min = "0" max = "2147483647"/><br/>
				Species: <input type = "text" maxlength = "254" required name="species"value = "<%= Encode.forHtml((String) request.getAttribute("insertspecies")) %>"/><br/>
				Proven in Park: <input type="checkbox" name="proveninpark" value = "<%= Encode.forHtml((String) request.getAttribute("insertproveninpark")) %>"/><br/>
				<input type="hidden" name="pagenumber" value="${currentpage}"/>
				
				<c:if test="${not empty inserterror}">
					<span style="color:red;">${inserterror}</span>
				</c:if>
				<input type = "submit" value = "insert"/>
			</form>
			<h3>Delete Entry by ID</h3>
				<form action="MainController" method = "post">
					<input type = "hidden" name = "action" value = "delete"/>
					ID: <input type = "number" required name="deleteid" value="<%= Encode.forHtml((String) request.getAttribute("deleteidvalue")) %>"/><br/>
					<input type="hidden" name="pagenumber" value="${currentpage}"/>
					<c:if test="${not empty deleteerror}">
						<span style="color:red;"><%= Encode.forHtml((String) request.getAttribute("deleteerror")) %></span>
					</c:if>
					<input type = "submit" value = "Delete"/>
				</form>
			
			<h3>Update Proven In Park</h3>
				<form action="MainController" method = "post">
					<input type = "hidden" name = "action" value = "update"/>
					Park: <input type = "text" maxlength = "254" required name="updatepark"value = "<%= Encode.forHtml((String) request.getAttribute("updateparkvalue")) %>"/><br/>
					Species: <input type = "text" maxlength = "254" required name="updatespecies" value = "<%= Encode.forHtml((String) request.getAttribute("updatespeciesvalue")) %>"/><br/>
					New Value:
					<select name="proveninpark">
					<option value="true">True</option>
					<option value="false">False</option>
					</select><br/>
					<c:if test="${not empty updateerror}">
						<span style="color:red;"><%= Encode.forHtml((String) request.getAttribute("updateerror")) %></span>
					</c:if>
					<input type="hidden" name="pagenumber" value="${currentpage}"/>
					<input type = "submit" value = "Update"/>
				</form>
		</div>
		<div class = "column-search">
			<h3> Search By Park</h3>
			<form action ="MainController" method="post">
				<input type="hidden" name="action" value="select"/>
				Park: <input type = "text" maxlength = "254" required name = "selectpark" value="<%= Encode.forHtml((String) request.getAttribute("selectparkvalue")) %>"required />
				<input type="hidden" name="pagenumber" value="${currentpage}"/>
				<c:if test="${not empty selectparkserror}">
					<span style="color:red;"><%= Encode.forHtml((String) request.getAttribute("selectparkserror")) %></span>
				</c:if>
				<input type ="submit" value = "Select" />
				</form>
				<c:choose>
					<c:when test="${issearched != true}">
					<br />
					</c:when>
					<c:when test="${empty parkentries}">
						<h3>Search Results</h3>
						No Entries Found
						<br />
					</c:when>
					<c:otherwise>
						<h3>Search Results</h3>
						<table border="1" class ="styled-table">
						<thead>
							<tr><th>Park</th><th>Species</th><th>ProvenInPark</th></tr>
						</thead>
						<tbody>
							<c:forEach var="element" items="${parkentries}">
							    <tr>
							        <td>${element.park}</td><td>${element.species}</td><td>${element.provenInPark}</td></td>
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