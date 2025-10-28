package Unit2Exp8;
import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class PartC extends HttpServlet {
    protected void doPost(HttpServletRequest r, HttpServletResponse s) throws ServletException, IOException {
        s.setContentType("text/html");
        PrintWriter o = s.getWriter();
        String id = r.getParameter("sid");
        String d = r.getParameter("date");
        String st = r.getParameter("status");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/test", "root", "");
            PreparedStatement ps = c.prepareStatement("insert into attendance values(?,?,?)");
            ps.setString(1, id);
            ps.setString(2, d);
            ps.setString(3, st);
            ps.executeUpdate();
            o.println("<h3>Attendance Recorded</h3>");
            c.close();
        } catch (Exception e) {
            o.println(e);
        }
    }
}
