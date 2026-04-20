<%-- 
    Document   : life
    Created on : 19 Oct, 2022, 5:55:11 PM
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
            String lname = request.getParameter("lastname");
            String gender = request.getParameter("gender");
            String email = request.getParameter("email");
            String phno= request.getParameter("phno");
            String dob = request.getParameter("dob");
            String pob = request.getParameter("pob");
            String actno = request.getParameter("actno");
            String ifcs = request.getParameter("ifcs");
            String micr = request.getParameter("micr");
            String bb = request.getParameter("bb");
            String aano = request.getParameter("aano");
            String pno = request.getParameter("pno");
            String address = request.getParameter("address");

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

                    query = "insert into spfinserv.life(fname,lname,gender,email,phno,dob,pob,actno,ifcs,micr,bb,aano,pno,address) values('"+fname+"','"+lname+"','"+gender+"','"+email+"',"+phno+",'"+dob+"','"+pob+"','"+actno+"','"+ifcs+"','"+micr+"','"+bb+"','"+aano+"','"+pno+"','"+address+"')";

                    System.out.println(query);

                    st.executeUpdate(query);
                    %>
                    <center><h1>One Row Inserted</h1></center>
                    <%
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
                     <form action='life.html'>
            <input type='submit' value='Back'>
        </form>
    </body>
</html>

