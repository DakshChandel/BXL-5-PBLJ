<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="java.sql.*, java.io.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-859-1">
<title>Employee Records</title>
<style>
body { font-family: Arial, sans-serif; margin: 20px; background-color: #f8f8f8; }
.container { background: white; padding: 25px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1); }
table { width: 100%; border-collapse: collapse; margin-top: 20px; }
th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
th { background-color: #007bff; color: white; }
.search-form { margin-bottom: 20px; padding: 15px; border: 1px solid #ccc; border-radius: 4px; }
.search-form input[type="text"] { padding: 8px; border: 1px solid #ccc; border-radius: 4px; }
.search-form input[type="submit"] { background-color: #28a745; color: white; padding: 8px 15px; border: none; border-radius: 4px; cursor: pointer; }
.nav { margin-bottom: 20px; }
.nav a { margin-right: 15px; text-decoration: none; color: #007bff; }
</style>
</head>
<body>
<div class="container">
    <h2>Employee Records (Part B)</h2>
    
    <%
        if (session.getAttribute("user") == null) {
            out.println("<p style='color:red;'>Access Denied. Please <a href='index.html'>login</a>.</p>");
            return;
        }
    %>
    
    <div class="nav">
        <a href="index.html">Login/Logout</a>
        <a href="attendance.jsp">Attendance Form (Part C)</a>
    </div>

    <h3>Search Employee by ID</h3>
    <div class="search-form">
        <form method="get" action="employee.jsp">
            Employee ID: <input type="text" name="empID" placeholder="Enter ID">
            <input type="submit" value="Search">
        </form>
    </div>

    <h3>Employee List</h3>

    <%
        final String DB_URL = "jdbc:mysql://localhost:3306/myportaldb";
        final String DB_USER = "root";
        final String DB_PASS = "password";
        
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        String searchID = request.getParameter("empID");
        String sql = "SELECT EmpID, Name, Salary FROM Employee";
        boolean isSearch = searchID != null && !searchID.isEmpty();
        
        if (isSearch) {
            sql += " WHERE EmpID = ?";
        }
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            ps = conn.prepareStatement(sql);
            
            if (isSearch) {
                ps.setInt(1, Integer.parseInt(searchID));
            }
            
            rs = ps.executeQuery();

            out.println("<table>");
            out.println("<tr><th>EmpID</th><th>Name</th><th>Salary</th></tr>");
            
            boolean found = false;
            while (rs.next()) {
                found = true;
                out.println("<tr>");
                out.println("<td>" + rs.getInt("EmpID") + "</td>");
                out.println("<td>" + rs.getString("Name") + "</td>");
                out.println("<td>" + rs.getDouble("Salary") + "</td>");
                out.println("</tr>");
            }
            out.println("</table>");
            
            if (isSearch && !found) {
                out.println("<p style='color:orange; margin-top: 15px;'>No employee found with ID: " + searchID + "</p>");
            } else if (!found && !isSearch) {
                out.println("<p style='margin-top: 15px;'>No employees found in the database. Check your setup.</p>");
            }

        } catch (Exception e) {
            out.println("<p style='color:red; margin-top: 15px;'>Database Error: " + e.getMessage() + "</p>");
            e.printStackTrace(new PrintWriter(out));
        } finally {
            if (rs != null) try { rs.close(); } catch (SQLException ignore) {}
            if (ps != null) try { ps.close(); } catch (SQLException ignore) {}
            if (conn != null) try { conn.close(); } catch (SQLException ignore) {}
        }
    %>
</div>
</body>
</html>