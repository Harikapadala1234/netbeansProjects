package preparestatement;
import java.sql.*;
public class PrepareStatement {

    
    public static void main(String[] args) {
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
              String query="select * from employee where dept=? and salary>?";
              PreparedStatement pst=con.prepareStatement(query);
              pst.setString(1,"cse");
              pst.setDouble(2,25000);
              ResultSet res=pst.executeQuery();
             System.out.println("eid"+"\t"+"name"+"\t"+"dept"+"\t"+"phone"+"\t"+"salary");
             while(res.next()){
                 String eid=res.getString("eid");
                 String ename=res.getString("ename");
                 String dept=res.getString("dept");
                 String phone=res.getString("phone");
                 String salary=res.getString("salary");
                 System.out.println(eid+"\t"+ename+"\t"+dept+"\t"+phone+"\t"+salary);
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
    }  
}
