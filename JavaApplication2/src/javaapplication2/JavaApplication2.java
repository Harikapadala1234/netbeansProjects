/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication2;

/**
 *
 * @author padala harika
 */
import java.sql.*;
public class JavaApplication2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        
       // package jdbc;




	    System.out.println("Getting All Rows from a table!");
	    Connection con = null;
	    String url    =  "jdbc:mysql://localhost:3306/";
	    String db     =  "school1";
	    String driver =  "com.mysql.jdbc.Driver";
	    String user   =  "root";
	    String pass   =  "root";
	    try{
	      Class.forName(driver).newInstance();
	      con = DriverManager.getConnection(url+db, user, pass);
	      
	        Statement st = con.createStatement();
	        String updateQuery="UPDATE student SET email='narendra@gmail' WHERE id=4;";
	        //st.execute("insert into school1.student(id,name,email) values ('4','narendra','nar@gmail')");
	        
	       // con.close();
	      int rowsAffected=st.executeUpdate(updateQuery);
                System.out.println(rowsAffected+"row(s) Updated.");
                String selectQuery="SELECT id,name,email from student where id=4";
                ResultSet res=st.executeQuery(selectQuery);
                System.err.println("id"+"\t"+"name"+"\t"+"email");
                while(res.next()){
                String id=res.getString("id");
                String name=res.getString("name");
                String email=res.getString("email");
                System.out.println(id+"\t\t"+name+"\t\t"+email);
                
            }
            con.close();}
	      catch (SQLException s){
                  System.out.println("SQL error:"+s);
	      
	      }   
              
	    
	    catch (Exception e){
	      e.printStackTrace();
	    }
	  }

	
	
	
	

}
    

    
    

