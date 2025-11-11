import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String empId = request.getParameter("empId");
        String url = "jdbc:mysql://localhost:3306/companydb";
        String user = "root";
        String pass = "password";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps;
            if (empId != null && !empId.isEmpty()) {
                ps = con.prepareStatement("SELECT * FROM Employee WHERE EmpID = ?");
                ps.setInt(1, Integer.parseInt(empId));
            } else {
                ps = con.prepareStatement("SELECT * FROM Employee");
            }
            ResultSet rs = ps.executeQuery();
            out.println("<html><body>");
            out.println("<h2>Employee Details</h2>");
            out.println("<table border='1'><tr><th>EmpID</th><th>Name</th><th>Salary</th></tr>");
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                out.println("<tr><td>" + rs.getInt("EmpID") + "</td><td>" + rs.getString("Name") +
                            "</td><td>" + rs.getDouble("Salary") + "</td></tr>");
            }
            out.println("</table>");
            if (!hasData) out.println("<p>No employee found.</p>");
            out.println("<br><a href='employee.html'>Back</a>");
            out.println("</body></html>");
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            out.println("<html><body><h3>Error: " + e.getMessage() + "</h3></body></html>");
        }
        out.close();
    }
}