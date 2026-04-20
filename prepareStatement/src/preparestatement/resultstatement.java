package preparestatement;
import java.sql.*;
public class resultstatement {
    public static void main(String args[]){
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
              String query="select * from employee";
              PreparedStatement pst=con.prepareStatement(query);
             
              ResultSet res=pst.executeQuery();
            System.out.println("id"+"\t"+"name"+"\t"+"salary"+"\t"+"email");
             while(res.next()){
                 String empid=res.getString("empid");
                 String ename=res.getString("ename");
                 String salary=res.getString("salary");
                 String email=res.getString("email");
                 System.out.println(empid+"\t"+ename+"\t"+salary+"\t"+email);
             }
            
          }catch(SQLException se){
              System.out.println("sql error"+se);
          }
          finally{
              con.close();
          }
    }catch(Exception e){
        e.printStackTrace();
    }
    }}
