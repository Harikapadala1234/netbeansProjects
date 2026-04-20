package address;
import java.sql.*;

public class Address
{
	public static void main(String[] args) 
	{
	    System.out.println("Getting All Rows from a table!");
	    Connection con = null;
	    String url    =  "jdbc:mysql://localhost:3306/";
	    String db     =  "address";
	    String driver =  "com.mysql.jdbc.Driver";
	    String user   =  "root";
	    String pass   =  "root";
	    try{
                Class.forName(driver).newInstance();
                con=DriverManager.getConnection(url+db,user,pass);
                try{
                    Statement st=con.createStatement();
                    st.execute("insert into employees(eid,ename,dept,phone) values (1,'hari','cse',9182601261),(2,'mani','ece',9701815648)");
                }
                catch(SQLException se){
                    se.printStackTrace();                                 
                }
                finally{
                   con.close();
                }
	    }
            catch(Exception e){
                e.printStackTrace();
            }
	  }
}
