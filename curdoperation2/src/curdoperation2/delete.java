package curdoperation2;
import java.sql.*;
public class delete {    
public static void main(String[] args) {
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
          Statement st=con.createStatement();
              String deleteQuery="delete from employee WHERE empid=103";
             int rowsAffected=st.executeUpdate(deleteQuery);
             System.out.println(rowsAffected+"row(s) delete.");
             con.close();
          }catch(SQLException se){
              System.out.println("Sql error"+se); 
          }catch(Exception e){
              e.printStackTrace();
          }
        }
}