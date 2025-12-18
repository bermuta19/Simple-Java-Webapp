
<%@ page contentType="text/html; charset=UTF-8" language = "java" %>
<!DOCTYPE html>
<html>
<head>
<title>Error</title>
</head>
<body>
    
	<h1>Error Message</h1>
		<div class="message">
		    
		    <% 
		    String errorMessage = (String) request.getAttribute("error"); 
		   	if(errorMessage != null) { 
		   	%>
		   	<p><strong>Error:</strong> <%= errorMessage %></p>
		   	<%
		   	} else{
		   	%>
		   		<p>An unexpected error occurred. Please try again later. </p>
		   	<%
		   	}
		   	%>
		</div>
		<a href = "<%= request.getContextPath() %>/MainController">Back to Home</a>

</body>
</html>
