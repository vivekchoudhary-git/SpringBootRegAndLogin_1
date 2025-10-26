<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

<form action="changepass" method="get">
<table border="3" bgcolor="green">
<tr><td>Username</td><td><input type="text" name="username"></td></tr>          
<tr><td>Phoneno</td><td><input type="text" name="phoneno"></td></tr>
<tr><td><input type="submit" value="change_password"></td></tr>
</table>
</form>

<!-- Display the change password status -->
    <c:if test="${not empty sessionScope.passmessage}">
        <div style="color: red;">
            <c:out value="${sessionScope.passmessage}" />
        </div>
    </c:if>
    
    <!-- to remove the passmessage value -->
    <%
    session.removeAttribute("passmessage");
    %>


</body>
</html>


<!-- NOTE: here username is email id -->