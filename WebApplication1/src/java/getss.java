import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;


@WebServlet("/UserServlet")
public class getss extends HttpServlet {
      @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String userId=request.getParameter("id");
       response.setContentType("text/html");
       response.getWriter().write("<h3>User details for id:"+userId+"</h3>");
       if(userId!=null&&!userId.isEmpty()){
           response.getWriter().write("<p>Name:Harika</p>");
           response.getWriter().write("<p>Email:Harika@gmail.com</p>");
       }else{
           response.getWriter().write("<p>No User id provided</p>");
       }
      
    }

  }
