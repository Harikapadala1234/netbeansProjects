/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package curdoperations;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.*;
/**
 *
 * @author padala harika
 */
public class Curdoperations {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */




/**
 *
 * @author MyPc
 */

        // TODO code application logic here
        
        Connection con = null;
        String url    =  "jdbc:mysql://localhost:3306/";
        String db     =  "crudoperators";
        String driver =  "com.mysql.jdbc.Driver";
        String user   =  "root";
        String pass   =  "root";
        //PreparedStatement pstmt=null;
        
        try
        {
            Class.forName(driver).newInstance();
	    con = DriverManager.getConnection(url+db, user, pass);
            try
            {
                Statement st = con.createStatement();
                st.execute("insert into crudoperators.createmp(id,fname,sname,dept,salary) values('3445','ram','raju','eee',7937)");
            }
            
            catch(SQLException se)
            {
                se.printStackTrace();
            }
            finally
            {
                con.close();
            }
        }
        catch (Exception e)
        {
	      e.printStackTrace();
	}
    }
}




   
