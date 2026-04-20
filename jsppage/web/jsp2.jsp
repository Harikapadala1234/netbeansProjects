<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Using Scriplets and expression</h1>
        <h3>using a scriptlet:</h3>
        <%
            int a=20;
            int b=30;
            int sum=a+b;
            out.println("sum from scriptlet:"+sum);
            %>
            <h3>Using an Expression:</h3>
            <%=a+b%>
    </body>
</html>
