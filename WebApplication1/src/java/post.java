import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/UserServlet")
public class post extends HttpServlet {

    // Handle GET request
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Retrieve the 'id' parameter from the query string (URL)
        String userId = request.getParameter("id");

        // Set response content type to HTML
        response.setContentType("text/html");

        // Write the response: Display the User ID or an error if no ID is provided
        response.getWriter().write("<h3>User Details for ID: " + (userId != null ? userId : "N/A") + "</h3>");

        if (userId != null && !userId.isEmpty()) {
            // Here you would normally fetch user details from a database
            // For simplicity, let's just display some dummy data
            response.getWriter().write("<p>Name: vinuthna</p>");
            response.getWriter().write("<p>Email: vinuthna@example.com</p>");
        } else {
            response.getWriter().write("<p>No User ID provided!</p>");
        }
    }

    // Handle POST request
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Retrieve the 'id' parameter from the form (POST data)
        String userId = request.getParameter("id");

        // Set response content type to HTML
        response.setContentType("text/html");

        // Write the response: Display the User ID or an error if no ID is provided
        response.getWriter().write("<h3>User Details for ID (POST): " + (userId != null ? userId : "N/A") + "</h3>");

        if (userId != null && !userId.isEmpty()) {
            // Here you would normally fetch user details from a database
            // For simplicity, let's just display some dummy data
            response.getWriter().write("<p>Name: vinuthna</p>");
            response.getWriter().write("<p>Email: vinuthna@example.com</p>");
        } else {
            response.getWriter().write("<p>No User ID provided in POST request!</p>");
        }
    }
}
