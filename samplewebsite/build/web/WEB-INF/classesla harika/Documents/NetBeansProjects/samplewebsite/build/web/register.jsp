<%@page import="java.sql.*" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<html>
<head>
    <title>Login Processing</title>
</head>
<body>
    <%
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

       
        if (username != null && password != null && !username.trim().isEmpty() && !password.trim().isEmpty()) {

            Connection con = null;
            PreparedStatement pst = null;

            String url    =  "jdbc:mysql://localhost:3306/";
            String db     =  "samplewebsite";
            String driver =  "com.mysql.jdbc.Driver";  // Keeping your existing driver
            String user   =  "root";
            String pass   =  "root";

            try {
                // Load MySQL driver
                Class.forName(driver).newInstance();

                // Establish connection
                con = DriverManager.getConnection(url + db, user, pass);

                // Use PreparedStatement for secure insertion
                String query = "INSERT INTO samplewebsite.register(username, email,password) VALUES (?, ?,?)";
                pst = con.prepareStatement(query);
                pst.setString(1, username);
                 pst.setString(2, email);
                pst.setString(3, password);

                int result = pst.executeUpdate();

                if (result > 0) {
                    out.println("<center><h1>One Row Inserted Successfully</h1></center>");
                } else {
                    out.println("<center><h1>Insertion Failed</h1></center>");
                }
            } catch (SQLException sqle) {
                out.println("<h2>Error: " + sqle.getMessage() + "</h2>");
                sqle.printStackTrace();
            } catch (Exception e) {
                out.println("<h2>Error: " + e.getMessage() + "</h2>");
                e.printStackTrace();
            } finally {
                // Close resources properly
                if (pst != null) pst.close();
                if (con != null) con.close();
            }
        } else {
            out.println("<h2 style='color:red;'>Please enter both username and password.</h2>");
        }
    %>

    <form action="register.html">
        <input type="submit" value="Back">
    </form>
</body>
</html>