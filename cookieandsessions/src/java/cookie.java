import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;

public class cookie extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Set a cookie with the username
        Cookie userCookie = new Cookie("username", "harika");
        userCookie.setMaxAge(60 * 60);  // Cookie will expire in 1 hour
        response.addCookie(userCookie); // Add the cookie to the response

        // Retrieve the cookie from the request
        Cookie[] cookies = request.getCookies();
        String username = "Not found";

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("username")) {
                    username = cookie.getValue(); // Get the value of the cookie
                    break;
                }
            }
        }

        // Send a response
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h1>Cookie Management Example</h1>");
        out.println("<p>Cookie with username: " + "harika" + "</p>");
    }
}
