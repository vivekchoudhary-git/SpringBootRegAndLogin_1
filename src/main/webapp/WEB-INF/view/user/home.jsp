<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

<h3> home page after user login</h3>

<a href="/logout">Logout</a>

<h1>User Details</h1>

<table border="5" bgcolor="aqua">
<tr><td>UID</td><td>${userData.uid}</td></tr>
<tr><td>Name</td><td>${userData.name}</td></tr>
<tr><td>Email</td><td>${userData.email}</td></tr>
<tr><td><a href="/user/changePassword">Change Password</a></td></tr>
</table>

</body>
</html>