/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package curdoperations;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author MyPc
 */
public class reademployee {
     public static void main(String a[])
    {
        Connection con = null;
        String url    =  "jdbc:mysql://localhost:3306/";
        String db     =  "crudoperations";
        String driver =  "com.mysql.jdbc.Driver";
        String user   =  "root";
        String pass   =  "root";
        try{
          Class.forName(driver).newInstance();
          con = DriverManager.getConnection(url+db, user, pass);
          try{
            Statement st = con.createStatement();

            ResultSet res = st.executeQuery("SELECT * FROM  crudoperations where dept='eee'");
            System.out.println("ID: " + "\t" + "ENAME: " + "\t"+"DEPARTMENT: ");
            while (res.next()) {
              String id = res.getString("id");
              String fname = res.getString("fname");
              String sname = res.getString("sname");
              String dept= res.getString("dept");
              System.out.println(id + "\t\t" + fname + "\t\t"+ sname +"\t\t" +dept);
            }
            con.close();
          }
          catch (SQLException s){
            System.out.println("SQL code does not execute."+s);
          }    
        }
        catch (Exception e){
          e.printStackTrace();
        }
    }
}


