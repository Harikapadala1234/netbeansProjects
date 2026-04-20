package curdoperation2;
import java.sql.*;
public class update {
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
              Statement st=con.createStatement();
              String updateQuery="UPDATE employee SET salary='40000' WHERE empid=101";
             int rowsAffected=st.executeUpdate(updateQuery);
             System.out.println(rowsAffected+"row(s) updated.");
             String selectQuery="select empid,ename,salary,email from employee where empid=101";
             ResultSet res=st.executeQuery(selectQuery);
             System.out.println("id"+"\t"+"name"+"\t"+"salary"+"\t"+"email");
             while(res.next()){
                 String empid=res.getString("empid");
                 String ename=res.getString("ename");
                 String salary=res.getString("salary");
                 String email=res.getString("email");
                 System.out.println(empid+"\t"+ename+"\t"+salary+"\t"+email);
             }
             con.close();
          }catch(SQLException se){
             System.out.println("Sql error"+se); 
          }
          catch (Exception e) {
            e.printStackTrace();
        }
          }  
}
