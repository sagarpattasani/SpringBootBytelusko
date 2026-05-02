
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
    <title>Update Customer</title>
    <link type="text/css" rel="stylesheet" href="/CrmApp/style.css">
</head>
<body>
    <div id="wrapper">
        <div id="header">
            <h1>Update Customer Information</h1>
        </div>
    </div>

    <form:form action="/CrmApp/registerCostumer" modelAttribute="customer">
        <table>
            <tr>
                <td><form:hidden path="id"/></td>
            </tr>
            <tr>
                <th>Customer First Name</th>
                <td><form:input path="firstName" /></td>
            </tr>
            <tr>
                <th>Customer Last Name</th>
                <td><form:input path="lastName" /></td>
            </tr>
            <tr>
                <th>Customer City</th>
                <td><form:input path="city" /></td>
            </tr>
            <tr>
                <td><input type="submit" value="Update" /></td>
            </tr>
        </table>
    </form:form>
</body>
</html>