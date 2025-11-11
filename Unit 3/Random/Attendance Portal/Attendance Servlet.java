import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AttendanceServlet")
public class AttendanceServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String studentId = request.getParameter("studentId");
        String date = request.getParameter("date");
        String status = request.getParameter("status");
        String url = "jdbc:mysql://localhost:3306/schooldb";
        String user = "root";
        String pass = "password";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Attendance (StudentID, Date, Status) VALUES (?, ?, ?)"
            );
            ps.setString(1, studentId);
            ps.setString(2, date);
            ps.setString(3, status);
            int result = ps.executeUpdate();
            out.println("<html><body>");
            if (result > 0)
                out.println("<h3>Attendance recorded successfully!</h3>");
            else
                out.println("<h3>Failed to record attendance.</h3>");
            out.println("<a href='attendance.jsp'>Back</a>");
            out.println("</body></html>");
            ps.close();
            con.close();
        } catch (Exception e) {
            out.println("<html><body><h3>Error: " + e.getMessage() + "</h3></body></html>");
        }
        out.close();
    }
}