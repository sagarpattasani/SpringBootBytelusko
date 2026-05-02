<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Telusko learning</title>
</head>
<body>
    <center>
        <h1 style='color: blue; text-align:center'>
            Display Data from an Array/Collection
        </h1>

        <c:forEach var="books" items="${book}">
            ${books} <br/>
        </c:forEach>

    </center>
</body>
</html>