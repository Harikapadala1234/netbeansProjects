package curdoperation2;

import java.sql.*;

public class create{
    public static void main(String[] args) 
	{
	    System.out.println("Getting All Rows from a table!");
	    Connection con = null;
	    String url    =  "jdbc:mysql://localhost:3306/";
	    String db     =  "curdoperation";
	    String driver =  "com.mysql.jdbc.Driver";
	    String user   =  "root";
	    String pass   =  "root";
            try{
            Class.forName(driver).newInstance();
                con=DriverManager.getConnection(url+db,user,pass);
                try{
                    Statement st=con.createStatement();
                    st.execute("insert into curdoperation. employee(empid,ename,salary,email)values(102,'swarna',22000,'swarna@gmail.com'),(103,'shyam',2500,'shyam@gmail.com')");
                }catch(SQLException se){
                    se.printStackTrace();
                }
                finally{
                    con.close();
                }
        }catch(Exception e){
            e.printStackTrace();
        }
        }
}
