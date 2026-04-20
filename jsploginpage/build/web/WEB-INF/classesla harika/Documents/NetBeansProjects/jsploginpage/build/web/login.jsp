<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Details</title>
</head>
<body>

    <h1>User Details</h1>

    <c:choose>
        <c:when test="${not empty userId}">
            <p>Looking up details for User ID: ${userId}</p>

            <c:choose>
                <c:when test="${userId eq '101'}">
                    <h2>Vinuthna</h2>
                    <p>Email: vinuthna@example.com</p>
                </c:when>
                <c:when test="${userId eq '102'}">
                    <h2>Sasank</h2>
                    <p>Email: sasank@example.com</p>
                </c:when>
                <c:otherwise>
                    <h2>No user found for ID: ${userId}</h2>
                    <p>Please try again with a valid User ID.</p>
                </c:otherwise>
            </c:choose>

        </c:when>
        <c:otherwise>
            <h2>Error: No User ID was provided!</h2>
            <p>Please enter a valid User ID on the previous page.</p>
        </c:otherwise>
    </c:choose>

    <br>
    <a href="use.html">Go Back to Lookup</a>

</body>
</html>
