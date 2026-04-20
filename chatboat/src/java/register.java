import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class register extends HttpServlet {

    // JDBC database credentials
    
     Connection con = null;
        String url    =  "jdbc:mysql://localhost:3306/";
        String db     =  "employees";
        String driver =  "com.mysql.jdbc.Driver";
        String user   =  "root";
        String pass   =  "root";
    
    
    // JDBC connection object
    //private Connection connection = null;

    @Override
    public void init() throws ServletException {
        super.init();
         try
        {
            Class.forName(driver).newInstance();
	    con = DriverManager.getConnection(url+db, user, pass);
            try (Statement st = con.createStatement()) {
                String createTableSQL = "CREATE TABLE IF NOT EXISTS student(" +
                                        "regno VARCHAR(50), " +
                                        "name VARCHAR(50), " +
                                        "email VARCHAR(50)," +
                                        "phno varchar, " +
                                        "address VARCHAR(50), " +
                                        "branch varchar(10))"; 
                                        
                st.execute(createTableSQL);
            }
        } catch (ClassNotFoundException ex) { 
             Logger.getLogger(register.class.getName()).log(Level.SEVERE, null, ex);
         } catch (InstantiationException ex) {
             Logger.getLogger(register.class.getName()).log(Level.SEVERE, null, ex);
         } catch (IllegalAccessException ex) {
             Logger.getLogger(register.class.getName()).log(Level.SEVERE, null, ex);
         } catch (SQLException ex) {
             Logger.getLogger(register.class.getName()).log(Level.SEVERE, null, ex);
         } 
    }

   @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Set content type for the response
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Serve the HTML form
        out.println("<html><body>");
        out.println("<h1>Employee Form</h1>");
        out.println("<form action='register' method='POST'>");
        out.println("regno: <input type='text' name='regno'><br>");
        out.println("name: <input type='text' name='name'><br>");
        out.println("email: <input type='text' name='email'><br>");
        out.println("phno: <input type='text' name='phno'><br>");
        out.println("address: <input type='text' name='address'><br>");
        out.println("branch: <input type='text' name='branch'><br>");
        out.println("<input type='submit' value='Submit'>");
        out.println("</form>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Set content type for the response
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get form data from the request
        String regno= request.getParameter("regno");
        String name= request.getParameter("name");
         String email= request.getParameter("email");
        String phno= request.getParameter("phno");
         String address= request.getParameter("address");
        String branch= request.getParameter("branch");
      
        // Insert the form data into the database
        String query = "INSERT INTO student(regno,name,email,phno,address,branch) VALUES (?,?,?,?,?,?)";

        try (PreparedStatement stmt = con.prepareStatement(query)) {
            // Set the parameters to avoid SQL injection
            stmt.setString(1, regno);
            stmt.setString(2, name);
            stmt.setString(3, email);
            stmt.setString(4,phno);
            stmt.setString(5, address);
            stmt.setString(6, branch);
            
            // Execute the update
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                out.println("<html><body>");
                out.println("<h2>Employee added successfully!</h2>");
                out.println("<p>regno: " + regno+ "</p>");
                out.println("<p>name:" + name + "</p>");
                out.println("<p>email: " + email+ "</p>");
                out.println("<p>phno:" + phno + "</p>");
                out.println("<p>address: " + address+ "</p>");
                out.println("<p>branch:" + branch + "</p>");
                out.println("<a href='studentform.html'>Go back</a>");
                out.println("</body></html>");
            } else {
                out.println("<h3>Error inserting data into the database.</h3>");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }

    @Override
    public void destroy() {
        // Close the connection when the servlet is destroyed
        try {
            if (con != null && !con.isClosed()) {
                con.close();
            }
        } catch (SQLException e) {
            Logger.getLogger(register.class.getName()).log(Level.SEVERE, null, e);
        }
    }
}