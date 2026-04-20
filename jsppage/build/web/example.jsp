<%@page language="java" contentType="text/html;charset=ISO-8859-1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Welcome to jsp</h1>
        <p>The current time is:<%=new java.util.Date()%></p>
        <jsp:include page="footer.jsp"/>
    </body>
</html>
