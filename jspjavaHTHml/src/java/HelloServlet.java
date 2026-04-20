
import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/hello") // Maps the servlet to the URL /hello
public class HelloServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Business Logic (Process the request)
        String name = request.getParameter("name"); // Get the user input from the form

        // Set the data to be passed to the JSP
        request.setAttribute("name", name);

        // Forward the request to a JSP page
        RequestDispatcher dispatcher = request.getRequestDispatcher("/getting.jsp");
        dispatcher.forward(request, response);
    }
}
