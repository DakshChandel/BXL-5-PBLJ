<%@ page language="java" contentType="text/html; charset=ISO-859-1"
    pageEncoding="ISO-859-1" import="java.sql.*, java.io.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-859-1">
<title>Student Attendance</title>
<style>
body { font-family: Arial, sans-serif; margin: 20px; background-color: #f8f8f8; display: flex; justify-content: center; align-items: flex-start; min-height: 100vh; }
.form-container { background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1); width: 400px; }
h2 { text-align: center; color: #333; margin-bottom: 25px; }
label { display: block; margin-bottom: 5px; font-weight: bold; }
input[type="text"], input[type="date"], select { width: 100%; padding: 10px; margin-bottom: 20px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
input[type="submit"] { background-color: #ffc107; color: #333; padding: 10px; border: none; border-radius: 4px; cursor: pointer; width: 100%; font-size: 16px; font-weight: bold; }
input[type="submit"]:hover { background-color: #e0a800; }
.nav { text-align: center; margin-top: 20px; }
.nav a { margin: 0 10px; text-decoration: none; color: #007bff; }
.message-success { color: green; font-weight: bold; text-align: center; margin-bottom: 15px; border: 1px solid #c3e6cb; background-color: #d4edda; padding: 10px; border-radius: 4px; }
.message-error { color: red; font-weight: bold; text-align: center; margin-bottom: 15px; border: 1px solid #f5c6cb; background-color: #f8d7da; padding: 10px; border-radius: 4px; }
</style>
</head>
<body>
<div class="form-container">
    <h2>Student Attendance Portal (Part C)</h2>

    <%
        final String DB_URL = "jdbc:mysql://localhost:3306/myportaldb";
        final String DB_USER = "root";
        final String DB_PASS = "password";

        if ("saveAttendance".equals(request.getParameter("action"))) {
            Connection connAtt = null;
            PreparedStatement psAtt = null;
            
            String studentId = request.getParameter("studentId");
            String date = request.getParameter("attDate");
            String status = request.getParameter("status");
            
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connAtt = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
                
                String insertSQL = "INSERT INTO Attendance (StudentID, AttDate, Status) VALUES (?, ?, ?)";
                psAtt = connAtt.prepareStatement(insertSQL);
                
                psAtt.setInt(1, Integer.parseInt(studentId));
                psAtt.setString(2, date);
                psAtt.setString(3, status);
                
                int rows = psAtt.executeUpdate();
                if (rows > 0) {
                    out.println("<div class='message-success'>Attendance saved successfully for Student ID: " + studentId + "</div>");
                } else {
                    out.println("<div class='message-error'>Failed to save attendance.</div>");
                }
                
            } catch (Exception e) {
                out.println("<div class='message-error'>Attendance Save Error: " + e.getMessage() + "</div>");
                e.printStackTrace(new PrintWriter(out));
            } finally {
                if (psAtt != null) try { psAtt.close(); } catch (SQLException ignore) {}
                if (connAtt != null) try { connAtt.close(); } catch (SQLException ignore) {}
            }
        }
    %>
    
    <form method="post" action="attendance.jsp">
        <input type="hidden" name="action" value="saveAttendance">
        <label for="studentId">Student ID:</label>
        <input type="text" id="studentId" name="studentId" required>

        <label for="attDate">Date:</label>
        <input type="date" id="attDate" name="attDate" required>

        <label for="status">Status:</label>
        <select id="status" name="status" required>
            <option value="Present">Present</option>
            <option value="Absent">Absent</option>
        </select>
        <input type="submit" value="Mark Attendance">
    </form>
    
    <div class="nav">
        <a href="index.html">Go to Login (Part A)</a>
        <a href="employee.jsp">View Employees (Part B)</a>
    </div>
</div>
</body>
</html>