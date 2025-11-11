import java.sql.*;
import java.util.*;

public class JDBC{
    private static final String URL = "jdbc:mysql://localhost:3306/your_database";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mainChoice;

        do {
            System.out.println("\nMain Menu");
            System.out.println("1. Fetch Employee Data");
            System.out.println("2. Product CRUD Operations");
            System.out.println("3. Student Management");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            mainChoice = sc.nextInt();
            sc.nextLine();

            switch (mainChoice) {
                case 1:
                    fetchEmployees();
                    break;
                case 2:
                    productCRUDMenu(sc);
                    break;
                case 3:
                    studentManagementMenu(sc);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (mainChoice != 4);

        sc.close();
    }

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static void fetchEmployees() {
        String query = "SELECT EmpID, Name, Salary FROM Employee";
        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("EmpID\tName\tSalary");
            while (rs.next()) {
                System.out.println(rs.getInt("EmpID") + "\t" + rs.getString("Name") + "\t" + rs.getDouble("Salary"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching employees: " + e.getMessage());
        }
    }

    private static void productCRUDMenu(Scanner sc) {
        int choice;
        do {
            System.out.println("\nProduct CRUD Menu");
            System.out.println("1. Create Product");
            System.out.println("2. Read Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    createProduct(sc);
                    break;
                case 2:
                    readProducts();
                    break;
                case 3:
                    updateProduct(sc);
                    break;
                case 4:
                    deleteProduct(sc);
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }

    private static void createProduct(Scanner sc) {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        String sql = "INSERT INTO Product (ProductID, ProductName, Price, Quantity) VALUES (?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            pst.setString(2, name);
            pst.setDouble(3, price);
            pst.setInt(4, qty);
            int rows = pst.executeUpdate();
            System.out.println(rows + " product(s) inserted.");
        } catch (SQLException e) {
            System.out.println("Insert error: " + e.getMessage());
        }
    }

    private static void readProducts() {
        String sql = "SELECT * FROM Product";
        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("ProductID\tProductName\tPrice\tQuantity");
            while (rs.next()) {
                System.out.println(rs.getInt("ProductID") + "\t\t" + rs.getString("ProductName") + "\t\t" +
                        rs.getDouble("Price") + "\t" + rs.getInt("Quantity"));
            }
        } catch (SQLException e) {
            System.out.println("Read error: " + e.getMessage());
        }
    }

    private static void updateProduct(Scanner sc) {
        System.out.print("Enter Product ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter new Product Name: ");
        String name = sc.nextLine();
        System.out.print("Enter new Price: ");
        double price = sc.nextDouble();
        System.out.print("Enter new Quantity: ");
        int qty = sc.nextInt();

        String sql = "UPDATE Product SET ProductName=?, Price=?, Quantity=? WHERE ProductID=?";
        try (Connection con = getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement pst = con.prepareStatement(sql)) {
                pst.setString(1, name);
                pst.setDouble(2, price);
                pst.setInt(3, qty);
                pst.setInt(4, id);
                int rows = pst.executeUpdate();
                if (rows > 0) {
                    con.commit();
                    System.out.println("Product updated.");
                } else {
                    con.rollback();
                    System.out.println("Product not found.");
                }
            } catch (SQLException e) {
                con.rollback();
                System.out.println("Update error: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.out.println("Transaction error: " + e.getMessage());
        }
    }

    private static void deleteProduct(Scanner sc) {
        System.out.print("Enter Product ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM Product WHERE ProductID=?";
        try (Connection con = getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement pst = con.prepareStatement(sql)) {
                pst.setInt(1, id);
                int rows = pst.executeUpdate();
                if (rows > 0) {
                    con.commit();
                    System.out.println("Product deleted.");
                } else {
                    con.rollback();
                    System.out.println("Product not found.");
                }
            } catch (SQLException e) {
                con.rollback();
                System.out.println("Delete error: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.out.println("Transaction error: " + e.getMessage());
        }
    }

    private static void studentManagementMenu(Scanner sc) {
        int choice;
        do {
            System.out.println("\nStudent Management Menu");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    updateStudent(sc);
                    break;
                case 4:
                    deleteStudent(sc);
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }

    static class Student {
        private int studentID;
        private String name;
        private String department;
        private int marks;

        public Student(int studentID, String name, String department, int marks) {
            this.studentID = studentID;
            this.name = name;
            this.department = department;
            this.marks = marks;
        }

        public int getStudentID() { return studentID; }
        public String getName() { return name; }
        public String getDepartment() { return department; }
        public int getMarks() { return marks; }

        @Override
        public String toString() {
            return studentID + "\t" + name + "\t" + department + "\t" + marks;
        }
    }

    private static void addStudent(Scanner sc) {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        String sql = "INSERT INTO Student (StudentID, Name, Department, Marks) VALUES (?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            pst.setString(2, name);
            pst.setString(3, dept);
            pst.setInt(4, marks);
            int rows = pst.executeUpdate();
            System.out.println(rows > 0 ? "Student added." : "Add failed.");
        } catch (SQLException e) {
            System.out.println("Add error: " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        String sql = "SELECT * FROM Student";
        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("ID\tName\tDepartment\tMarks");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("StudentID") + "\t" +
                    rs.getString("Name") + "\t" +
                    rs.getString("Department") + "\t" +
                    rs.getInt("Marks"));
            }
        } catch (SQLException e) {
            System.out.println("View error: " + e.getMessage());
        }
    }

    private static void updateStudent(Scanner sc) {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter new Name: ");
        String name = sc.nextLine();
        System.out.print("Enter new Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter new Marks: ");
        int marks = sc.nextInt();

        String sql = "UPDATE Student SET Name=?, Department=?, Marks=? WHERE StudentID=?";
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, name);
            pst.setString(2, dept);
            pst.setInt(3, marks);
            pst.setInt(4, id);
            int rows = pst.executeUpdate();
            System.out.println(rows > 0 ? "Student updated." : "Student not found.");
        } catch (SQLException e) {
            System.out.println("Update error: " + e.getMessage());
        }
    }

    private static void deleteStudent(Scanner sc) {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM Student WHERE StudentID=?";
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            int rows = pst.executeUpdate();
            System.out.println(rows > 0 ? "Student deleted." : "Student not found.");
        } catch (SQLException e) {
            System.out.println("Delete error: " + e.getMessage());
        }
    }
}