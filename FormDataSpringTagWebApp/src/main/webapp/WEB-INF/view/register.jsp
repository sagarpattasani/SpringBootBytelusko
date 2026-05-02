<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<center> 
<h1 style ='color:red; text-align: center'> Registrartion application </h1>

<form:form method="post" modelAttribute="emp">
<table>

<tr>

<th> Employees Id</th>

<td> <form:input  path="id"/></td>

</tr>


<tr>

<th> Employees Name</th>

<td> <form:input  path="ename"/></td>



</tr>


<tr>

<th> Employees city</th>

<td> <form:input  path="ecity"/></td>

</tr>

<tr>

<th> Employees salary</th>

<td> <form:input  path="esalary"/></td>

</tr>

<tr>

<td> <input type="submit" value="Register"> </td>

</tr>

</table>

</form:form>

</center>

</body>
</html>