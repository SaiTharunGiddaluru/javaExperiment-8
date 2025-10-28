package Unit2Exp8;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class PartA extends HttpServlet {
    protected void doPost(HttpServletRequest r, HttpServletResponse s) throws ServletException, IOException {
        s.setContentType("text/html");
        PrintWriter o = s.getWriter();
        String u = r.getParameter("user");
        String p = r.getParameter("pass");
        if (u.equals("admin") && p.equals("1234"))
            o.println("<h2>Welcome " + u + "</h2>");
        else
            o.println("<h3>Invalid Login</h3>");
    }
}
