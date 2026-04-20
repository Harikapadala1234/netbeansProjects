import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class chatservlet extends HttpServlet {
    private static final Logger logger = Logger.getLogger(chatservlet.class.getName());

    // Handle POST requests to send a message
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String sender = request.getParameter("sender");
        String text = request.getParameter("text");
        String roomIdStr = request.getParameter("room_id");

        // Validate inputs
        if (sender == null || sender.isEmpty() || text == null || text.isEmpty() || roomIdStr == null || roomIdStr.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("Sender, text, and room_id are required.");
            return;
        }
	int roomId;
        try {
            roomId = Integer.parseInt(roomIdStr);  // Parse room_id to an integer
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("Invalid room_id");
            return;
        }

        Connection con = null;
        PreparedStatement pst = null;
        try {
            // Database connection details
            String url = "jdbc:mysql://localhost:3306/";
            String db = "chatApplication";
            String driver = "com.mysql.jdbc.Driver";
            String user = "root";
            String pass = "root";

            // Connect to the database
            Class.forName(driver).newInstance();
            con = DriverManager.getConnection(url + db, user, pass);

            // Insert message into the database
            String query = "INSERT INTO message (room_id, sender, text) VALUES (?, ?, ?)";
            pst = con.prepareStatement(query);
            pst.setInt(1, roomId);
            pst.setString(2, sender);
            pst.setString(3, text);
            pst.executeUpdate();

            // Send success response
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("Message Sent Successfully");

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error while sending message", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("Database error: " + e.getMessage());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException ex) {
            logger.log(Level.SEVERE, "Database connection setup failed", ex);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("Internal server error: " + ex.getMessage());
        } finally {
            // Close resources safely with try-with-resources (Java 7 and later)
            try {
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                logger.log(Level.SEVERE, "Error closing database resources", e);
            }
        }
    }

    // Handle GET requests (optional, return 405 if not supported)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
        response.getWriter().write("GET method is not supported by this servlet.");
    }
}