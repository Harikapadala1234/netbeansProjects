<%-- 
    Document   : createcust_db
    Created on : 5 Oct, 2022, 11:05:25 AM
    Author     : MyPc
--%>

<%@page import="java.sql.*" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.Scanner"%>

<html>
    <head>
    </head>
    <body>
        <%
            String fname = request.getParameter("firstname");
            String lname = request.getParameter("lastname");
            String gender = request.getParameter("gender");
            String email = request.getParameter("email");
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

                    query = "insert into spfinserv.customer(fname,lname,gender,email,dob,pob,actno,ifcs,micr,bb,aano,pno,address) values('"+fname+"','"+lname+"','"+gender+"','"+email+"','"+dob+"','"+pob+"','"+actno+"','"+ifcs+"','"+micr+"','"+bb+"','"+aano+"','"+pno+"','"+address+"')";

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
                     <form action='creatcust.html'>
            <input type='submit' value='Back'>
        </form>
    </body>
</html>