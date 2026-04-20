<%-- 
    Document   : display_cust
    Created on : 7 Oct, 2022, 10:35:19 AM
    Author     : MyPc
--%>

<%@page import="java.sql.*" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%
            String fname = request.getParameter("firstname");

            Connection con = null;
            String url    =  "jdbc:mysql://localhost:3306/";
            String db     =  "spfinserv";
            String driver =  "com.mysql.jdbc.Driver";
            String user   =  "root";
            String pass   =  "root";
            String query = "";

            try
            {
                Class.forName(driver).newInstance();
                con = DriverManager.getConnection(url+db, user, pass);
                try
                {
                    Statement st = con.createStatement();
                    String q = "select * from spfinserv.customer where fname='"+fname+"'";
                    ResultSet rs = st.executeQuery(q);
                    
                    if(rs.next())
                    {
                        %>
                        <font color='green'><h1>User Exists</h1></font>
                        <table>
                            <tr>
                                <td>First Name</td>
                                <td>:</td>
                                <td><%=rs.getString("fname")%></td>
                            </tr>
                            <tr>
                                <td>Last Name</td>
                                <td>:</td>
                                <td><%=rs.getString("lname")%></td>
                            </tr>
                            <tr>
                                <td>Gender</td>
                                <td>:</td>
                                <td><%=rs.getString("gender")%></td>
                            </tr>
                            <tr>
                                <td>Email</td>
                                <td>:</td>
                                <td><%=rs.getString("email")%></td>
                            </tr>
                            <tr>
                                <td>Date of Birth</td>
                                <td>:</td>
                                <td><%=rs.getString("dob")%></td>
                            </tr>
                            <tr>
                                <td>Address</td>
                                <td>:</td>
                                <td><%=rs.getString("address")%></td>
                            </tr>
                            <tr>
                                <td>Timestamp</td>
                                <td>:</td>
                                <td><%=rs.getString("datetime")%></td>
                            </tr>
                        </table>
                        <%
                    }
                    else
                    {
                        %>
                        <font color='red'><h1>User Doesnot Exit</h1></font>
                        <%
                    }
                    
                    
                    con.close();
                }
                catch(SQLException sqle)
                {
                        sqle.printStackTrace();
                }
            }
            catch(Exception e)
            {
                    e.printStackTrace();
            }
        %>
        <form action='display.html'>
            <input type='submit' value='Back'>
        </form>        
    </body>
</html>
