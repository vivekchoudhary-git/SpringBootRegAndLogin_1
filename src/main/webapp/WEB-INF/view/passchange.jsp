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

<form action="newpass" method="post">
<table border="3" bgcolor="green">
<tr><td>New Password</td><td><input type="text" name="newpassword"></td></tr>          
<tr><td>Confirm Password</td><td><input type="text" name="confirmpassword"></td></tr>
<tr><td><input type="hidden" name="uid" value="${uid}"></td></tr>
<tr><td><input type="submit" value="submit_password"></td></tr>
</table>
</form>

<!-- Display the new password status -->
    <c:if test="${not empty sessionScope.newpassmsg}">
        <div style="color: red;">
            <c:out value="${sessionScope.newpassmsg}" />
        </div>
    </c:if>
    
    <!-- to remove the newpassmsg value -->
    <%
    session.removeAttribute("passmessage");
    %>


</body>
</html>