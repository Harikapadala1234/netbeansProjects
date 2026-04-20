import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.annotation.WebServlet;


@WebServlet("/jobapp")

public class jobapp extends HttpServlet {

    // JDBC database credentials
    
     Connection con = null;
        String url    =  "jdbc:mysql://localhost:3306/";
        String db     =  "tailor";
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
                String createTableSQL = "CREATE TABLE IF NOT EXISTS jobapp(" +
                                        "name VARCHAR(50), " +
                                        "email VARCHAR(50)," +
                                         "phno  bigint(12),"  +
                                          "address varchar(100),"+
                                           "yearofexp int(10))";
                st.execute(createTableSQL);
            }
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(login.class.getName()).log(Level.SEVERE, null, ex);
            throw new ServletException("Database connection error.", ex);
        } catch (InstantiationException | IllegalAccessException ex) {
             Logger.getLogger(login.class.getName()).log(Level.SEVERE, null, ex);
         }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Set content type for the response
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Serve the HTML form
        out.println("<html><body>");
        out.println("<h1>Job Registration FORM</h1>");
        out.println("<form action='jobapp' method='POST'>");
        out.println("name: <input type='text' name='name'><br>");
        out.println("email: <input type='text' name='email'><br>");
         out.println("phno: <input type='tel' name='phno'><br>");
        out.println("address: <input type='text' name='address'><br>");
         out.println("year of experience<input type='text' name='yearofexp'><br>");
      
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
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phno=request.getParameter("phno");
        String address=request.getParameter("address");
        String yearofexp=request.getParameter("yearofexp");
        

        // Insert the form data into the database
        String query = "INSERT INTO jobapp(name,email,phno,address,yearofexp) VALUES (?,?,?,?,?)";

        try (PreparedStatement stmt = con.prepareStatement(query)) {
            // Set the parameters to avoid SQL injection
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3,phno);
            stmt.setString(4,address);
            stmt.setString(5,yearofexp);
         

            // Execute the update
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                out.println("<html><body>");
                out.println("<h2>Application successfull!</h2>");
                out.println("<p>name: " + name + "</p>");
                out.println("<p>email: " + email + "</p>");
                out.println("<p>phno: " + phno + "</p>");
                out.println("<p>address: " + address + "</p>");
                out.println("<p>yearofexp: " + yearofexp + "</p>");
                out.println("<a href='index.html'>Go back</a>");
                out.println("</body></html>");
            } else {
                out.println("<h3>Error inserting data into the database.</h3>");
            }
        } catch (SQLException e) {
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
            Logger.getLogger(login.class.getName()).log(Level.SEVERE, null, e);
        }
    }
}
