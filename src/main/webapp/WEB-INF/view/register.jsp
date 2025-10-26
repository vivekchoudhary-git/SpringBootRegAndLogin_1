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
<h3>register page</h3>

<f:form action="createUser" modelAttribute="userbind" method="post">
<table border="3" bgcolor="yellow">
<tr><td>Name</td><td><f:input path="name"/></td></tr>
<tr><td>Email</td><td><f:input path="email"/></td></tr>
<tr><td>Address</td><td><f:input path="address"/></td></tr>
<tr><td>Qualification</td><td><f:input path="qualification"/></td></tr>
<tr><td>PhoneNo</td><td><f:input path="phoneno"/></td></tr>
<tr><td>Password</td><td><f:password path="password"/></td></tr>
<tr><td><input type="submit"></td></tr>
</table>
</f:form>

<!-- Display the registration status -->
    <c:if test="${not empty sessionScope.regstatus}">
        <div style="color: red;">
            <c:out value="${sessionScope.regstatus}" />
        </div>
    </c:if>
    
    <!-- to remove the regstatus value -->
    <%
    session.removeAttribute("regstatus");
    %>

</body>
</html>