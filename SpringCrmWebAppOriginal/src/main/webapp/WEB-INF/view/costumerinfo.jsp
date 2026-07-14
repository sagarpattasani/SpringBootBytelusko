<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
    <title>CRM Application</title>
    <link type="text/css" rel="stylesheet" href="/CrmApp/style.css">
</head>
<body>
    <div id="wrapper">
        <div id="header">
            <h1>Customer Relationship Management Application</h1>
        </div>
    </div>

    <div id="container">
        <div id="content">
            <input type="button" value="Register Customer"
                onClick="window.location.href='/CrmApp/showForm'; return false;"
                class="add-button" />
            <table>
                <tr>
                    <th>First Name</th>
                    <th>Last Name</th>
                    <th>City</th>
                    <th>Update Data</th>
                    <th>Delete Data</th>
                </tr>

                <c:forEach var="customer" items="${customers}">
                    <c:url var="UpdateLink" value="/updateForm">
                        <c:param name="cxid" value="${customer.id}" />
                    </c:url>
                    
                    
                    <c:url var="DeleteLink" value="/deleteForm">
                        <c:param name="cxid" value="${customer.id}" />
                    </c:url>
                    
                    
                    <tr>
                        <td>${customer.firstName}</td>
                        <td>${customer.lastName}</td>
                        <td>${customer.city}</td>
                        <td><a href="${UpdateLink}">Update Information</a></td>
                        <td><a href="${DeleteLink}">Delete Information</a></td>
                    </tr>
                </c:forEach>
            </table>
        </div>
    </div>
</body>
</html>