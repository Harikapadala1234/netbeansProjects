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
public class updateemployee {
    public static void main(String a[])
    {
        Connection con = null;
        String url    =  "jdbc:mysql://localhost:3306/";
        String db     =  "crudoperations";
        String driver =  "com.mysql.jdbc.Driver";
        String user   =  "root";
        String pass   =  "root";
        try {
            // Load the MySQL JDBC driver
            Class.forName(driver).newInstance();
            con = DriverManager.getConnection(url + db, user, pass);
            
            // Create statement
            Statement st = con.createStatement();
            
            // Corrected SQL query for UPDATE operation
            String updateQuery = "UPDATE crudoperations SET salary = 6754, dept = 'CSE' WHERE id = 2544";
            
            // Execute the update query
            int rowsAffected = st.executeUpdate(updateQuery);
            System.out.println(rowsAffected + " row(s) updated.");
            
//rowsAffected
//The term int rowsAffected typically refers to an integer variable in programming, 
//often used to store the number of rows that were affected by a database operation 
//(such as an SQL query for insert, update, or delete).
//For example, when executing a query like an UPDATE or DELETE in a database, 
//the result will often return the number of rows that were modified,
//and this value is commonly stored in an integer variable like rowsAffected.
            
// You may optionally fetch and print updated data (optional step)
            String selectQuery = "SELECT id, salary, dept FROM createmp WHERE id = 2544";
            ResultSet res = st.executeQuery(selectQuery);
            
            // Print the updated information
            System.out.println("ID: " + "\t" + "SALARY: " + "\t" + "DEPARTMENT: ");
            while (res.next()) {
                String id = res.getString("id");
                String salary = res.getString("salary");
                String dept = res.getString("dept");
                System.out.println(id + "\t\t" + salary + "\t\t" + dept);
            }

            // Close the connection
            con.close();
        } catch (SQLException s) {
            System.out.println("SQL error: " + s);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}




