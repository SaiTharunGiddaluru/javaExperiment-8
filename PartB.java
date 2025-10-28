package Unit2Exp8;
import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class PartB extends HttpServlet {
    protected void doGet(HttpServletRequest r, HttpServletResponse s) throws ServletException, IOException {
        s.setContentType("text/html");
        PrintWriter o = s.getWriter();
        String id = r.getParameter("id");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/test", "root", "");
            Statement st = c.createStatement();
            ResultSet rs;
            if (id != null && !id.isEmpty())
                rs = st.executeQuery("select * from employee where EmpID=" + id);
            else
                rs = st.executeQuery("select * from employee");
            o.println("<table border=1><tr><th>ID</th><th>Name</th><th>Salary</th></tr>");
            while (rs.next())
                o.println("<tr><td>" + rs.getInt(1) + "</td><td>" + rs.getString(2) + "</td><td>" + rs.getFloat(3) + "</td></tr>");
            o.println("</table>");
            c.close();
        } catch (Exception e) {
            o.println(e);
        }
    }
}
