<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
   <%--  <%@ taglib uri="http://www.springframework.org/tags/form" prefix="f" %> --%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

<h3>login page</h3>

<%-- <f:form action="login" method="post" modelAttribute="loginbind">
<table border="4" bgcolor="green">
<tr><td>Username</td><td><f:input path="email"/></td></tr>
<tr><td>Password</td><td><f:input path="password"/></td></tr>
<tr><td><input type="submit" value="login"></td></tr>
</table>
</f:form> --%>


<form action="login" method="post">
<table border="3" bgcolor="green">
<tr><td>Username</td><td><input type="text" name="username"></td></tr>          
<tr><td>Password</td><td><input type="password" name="password"></td></tr>
<tr><td><input type="submit"></td></tr>
<tr><td bgcolor="grey"><a href="forgotpass">Forgot Password</a></td></tr>
</table>
</form>

    
    <c:if test="${not empty sessionScope.SPRING_SECURITY_LAST_EXCEPTION}">
    <c:choose>
        <c:when test="${sessionScope.SPRING_SECURITY_LAST_EXCEPTION.message == 'Bad credentials'}">
            <p class="text-center text-danger fs-5">Invalid username or password. Please try again.</p>
        </c:when>
        <c:when test="${sessionScope.SPRING_SECURITY_LAST_EXCEPTION.message == 'User is disabled'}">
            <p class="text-center text-danger fs-5">Your account is disabled. Contact support.</p>
        </c:when>
        <c:otherwise>
            <p class="text-center text-danger fs-5">
                <c:out value="${sessionScope.SPRING_SECURITY_LAST_EXCEPTION.message}" />
            </p>
        </c:otherwise>
    </c:choose>
</c:if>
    
<%
    // Remove the attribute if it exists
    session.removeAttribute("SPRING_SECURITY_LAST_EXCEPTION");
%>


<c:if test="${param.logout eq 'true'}">
    <p class="text-center text-success fs-5">Logout Successfully</p>
</c:if>

</body>
</html>


               <!-- =============== NOTE ================== -->
               
   <!-- <tr><td>Username</td><td><input type="text" name="username"></td></tr> -->
   
   <!-- over here name must be username only otherwise it would cause error -->
   
   <!-- NOTE: here username is email id -->
