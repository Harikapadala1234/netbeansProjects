import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;


@WebServlet("/UserServlet")
public class getid extends HttpServlet {
    private String[] getUserDetails(String userId){
        if("1234".equals(userId)){
            return new String[]{"vinuthna","vinuthna@gmail.com"};
        }
        else if("2345".equals(userId)){
         return new String[]{"Harika","Harika@gmail.com"};
    }
        return null;
    }
      @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String userId=request.getParameter("id");
         response.setContentType("text/html");
        if(userId!=null&&!userId.isEmpty()){
           String[] userDetails=getUserDetails(userId);
            if(userDetails!=null){
           response.getWriter().write("<h3>User details for id:"+userId+"</h3>");
           response.getWriter().write("<p>Name:"+userDetails[0]+"</p>");
           response.getWriter().write("<p>Email:"+userDetails[1]+"</p>");
       }else{
              response.getWriter().write("<h3>No data found for User ID:"+userId+"</h3>");
            }}
            else{
           response.getWriter().write("<p>No User id provided</p>");
       }
      
    }

  }
