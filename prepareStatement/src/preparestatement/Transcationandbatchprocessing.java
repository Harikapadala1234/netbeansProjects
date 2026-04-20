package preparestatement;
import java.sql.*;
public class Transcationandbatchprocessing {
     public static void main(String args[]){
          System.out.println("Getting All Rows from a table!");
	    Connection con = null;
	    String url    =  "jdbc:mysql://localhost:3306/";
	    String db     =  "address";
	    String driver =  "com.mysql.jdbc.Driver";
	    String user   =  "root";
	    String pass   =  "root";
            String insertQuery="insert into employee(eid,ename,dept,phone,salary)values(?,?,?,?,?) ";
            String updateQuery="update employee set dept='ece' where eid=1";
          try{
            Class.forName(driver).newInstance();
          con=DriverManager.getConnection(url+db,user,pass);
          con.setAutoCommit(false);
          try(PreparedStatement insertstmt=con.prepareStatement(insertQuery);
                  PreparedStatement updatestmt=con.prepareStatement(updateQuery)){
              insertstmt.setInt(1,3);
              insertstmt.setString(2,"harika");   
              insertstmt.setString(3,"Cse");    
              insertstmt.setString(4,"9182601261");   
              insertstmt.setDouble(5,30000);
              insertstmt.addBatch();
              insertstmt.setInt(1,4);
              insertstmt.setString(2,"hari");   
              insertstmt.setString(3,"ece");    
              insertstmt.setString(4,"8008387552");   
              insertstmt.setDouble(5,25000);
              insertstmt.addBatch();  
              updatestmt.addBatch();
              int[] insertResults=insertstmt.executeBatch();
              int[] updateResults=updatestmt.executeBatch();
              con.commit();
              System.out.println("Batch Executed Successfully");
              System.out.println("insert operation"+insertResults.length);
              System.out.println("update operation"+updateResults.length);
          }
          
          catch(SQLException se){
              if(con!=null){
                  System.out.println("rolling back the transcations....");
                  con.rollback();
              }
              se.printStackTrace();
          }
          }catch(SQLException|ClassNotFoundException|InstantiationException|IllegalAccessException e){
              
              e.printStackTrace();
          }
          finally{
              if(con!=null){
                  try{
                      con.setAutoCommit(true);
                      con.close();
                  }catch(SQLException e){
                      e.printStackTrace();
                  }
              }
          }
    }
}

