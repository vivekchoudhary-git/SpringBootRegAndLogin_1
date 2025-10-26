<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="f" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h2>Change Password</h2>

<%-- <f:form action="updatePassword" method="put">

<table border="4" bgcolor="pink">
<tr><td>Old Password</td><td><f:input path="oldpass"/></td></tr>
<tr><td>New Password</td><td><f:password path="newpass"/></td></tr>
<tr><td><input type="submit"></td></tr>
</table>

</f:form> --%>

<form action="updatePassword" method="get">
<table border="4" bgcolor="pink">
<tr><td>Old Password</td><td><input type="text" name="oldpass"></td></tr>
<tr><td>New Password</td><td><input type="text" name="newpass"></td></tr>
<tr><td><input type="submit"></td></tr>
</table>
</form>

<!-- Display the Change Password status -->
    <c:if test="${not empty sessionScope.message}">
        <div style="color: red;">
            <c:out value="${sessionScope.message}" />
        </div>
    </c:if>
    
    <!-- to remove the session message value -->
    <%
    session.removeAttribute("message");
    %>

</body>
</html>