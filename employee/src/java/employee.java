import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class employee extends HttpServlet {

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
                String createTableSQL = "CREATE TABLE IF NOT EXISTS emp (" +
                                        "eid VARCHAR(10), " +
                                        "ename VARCHAR(50), " +
                                        "dept VARCHAR(20), " +
                                        "phone BIGINT)";
                st.execute(createTableSQL);
            }
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(employee.class.getName()).log(Level.SEVERE, null, ex);
            throw new ServletException("Database connection error.", ex);
        } catch (InstantiationException ex) {
             Logger.getLogger(employee.class.getName()).log(Level.SEVERE, null, ex);
         } catch (IllegalAccessException ex) {
             Logger.getLogger(employee.class.getName()).log(Level.SEVERE, null, ex);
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
        out.println("<form action='employee' method='POST'>");
        out.println("Employee ID: <input type='text' name='eid'><br>");
        out.println("Employee Name: <input type='text' name='ename'><br>");
        out.println("Department: <input type='text' name='dept'><br>");
        out.println("Phone: <input type='text' name='phone'><br>");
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
        String eid = request.getParameter("eid");
        String ename = request.getParameter("ename");
        String dept = request.getParameter("dept");
          String phone = request.getParameter("phone");
        // Insert the form data into the database
        String query = "INSERT INTO emp (eid, ename, dept,phone) VALUES (?, ?, ?,?)";

        try (PreparedStatement stmt = con.prepareStatement(query)) {
            // Set the parameters to avoid SQL injection
            stmt.setString(1, eid);
            stmt.setString(2, ename);
            stmt.setString(3, dept);
            stmt.setString(4, phone);
            // Execute the update
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                out.println("<html><body>");
                out.println("<h2>Employee added successfully!</h2>");
                out.println("<p>Employee ID: " + eid + "</p>");
                out.println("<p>Employee Name: " + ename + "</p>");
                out.println("<p>Department: " + dept + "</p>");
                out.println("<p>Phone " + phone+ "</p>");
                out.println("<a href='employee.html'>Go back</a>");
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
            Logger.getLogger(employee.class.getName()).log(Level.SEVERE, null, e);
        }
    }
}


