import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class GetMessagesServlet extends HttpServlet {
    // Handle GET request to fetch messages for the specified room and sender
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Retrieve room_id and sender from request parameters
        String roomIdStr = request.getParameter("room_id");
        String sender = request.getParameter("sender");

        // Make sure room_id and sender are provided
        if (roomIdStr == null || roomIdStr.isEmpty() || sender == null || sender.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("Room ID and Sender are required");
            return;
        }

        int roomId;
        try {
            // Parse the room ID to an integer
            roomId = Integer.parseInt(roomIdStr);
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("Invalid Room ID");
            return;
        }

        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            // Database connection details
            String url = "jdbc:mysql://localhost:3306/";
            String db = "chatapplication";
            String driver = "com.mysql.jdbc.Driver";
            String user = "root";
            String pass = "root";

            // Connect to the database
            Class.forName(driver).newInstance();
            con = DriverManager.getConnection(url + db, user, pass);

            // Query to get messages for the specified room and sender
            String query = "SELECT sender, text, timestamp FROM message WHERE room_id = ? AND sender = ? ORDER BY timestamp";
            pst = con.prepareStatement(query);
            pst.setInt(1, roomId);
            pst.setString(2, sender);
            rs = pst.executeQuery();

            // Set response content type to JSON
            response.setContentType("application/json");

            // Build the JSON response
            StringBuilder jsonResponse = new StringBuilder("[");

            boolean foundMessages = false;  // Flag to track if any messages were found
            while (rs.next()) {
                foundMessages = true;
                jsonResponse.append("{");
                jsonResponse.append("\"sender\":\"").append(rs.getString("sender")).append("\",");
                jsonResponse.append("\"text\":\"").append(rs.getString("text")).append("\",");
                jsonResponse.append("\"timestamp\":\"").append(rs.getTimestamp("timestamp")).append("\"");
                jsonResponse.append("},");
            }

            // Remove the last comma if any messages were fetched
            if (jsonResponse.length() > 1) {
                jsonResponse.setLength(jsonResponse.length() - 1);  // Remove trailing comma
            }

            jsonResponse.append("]");

            // If no messages found, return a message indicating so
            if (!foundMessages) {
                jsonResponse = new StringBuilder("[{\"message\":\"No messages found for this sender\"}]");
            }

            // Send the JSON response to the client
            response.getWriter().write(jsonResponse.toString());

        } catch (SQLException e) {
            // Handle database connection or query errors
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("Database error: " + e.getMessage());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException ex) {
            Logger.getLogger(GetMessagesServlet.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            // Close the resources
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}