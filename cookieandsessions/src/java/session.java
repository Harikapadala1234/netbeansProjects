import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;


public class session extends HttpServlet {

  
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session=request.getSession(true);
        String username="vinuthna";
        session.setAttribute("username",username);
        response.setContentType("text/html");
        PrintWriter out=response.getWriter();
        out.println("<h1>Session Management Example</h1>");
        out.println("<p>User Logged in:"+session.getAttribute("username")+"</p>");            
        }
    

    

}
