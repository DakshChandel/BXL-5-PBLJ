package com.sms.main;
import com.sms.config.AppConfig;
import com.sms.dao.StudentDAO;
import com.sms.model.Course;
import com.sms.model.Student;
import com.sms.service.FeeService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        StudentDAO studentDAO = context.getBean(StudentDAO.class);
        FeeService feeService = context.getBean(FeeService.class);
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1.Add 2.View 3.Update 4.Delete 5.Pay 6.Refund 7.Exit");
            int ch = sc.nextInt();
            if (ch == 7) break;
            switch (ch) {
                case 1:
                    Student s = new Student();
                    Course c = new Course();
                    System.out.print("Enter name: ");
                    s.setName(sc.next());
                    System.out.print("Enter course name: ");
                    c.setCourseName(sc.next());
                    System.out.print("Enter duration: ");
                    c.setDuration(sc.next());
                    s.setCourse(c);
                    s.setBalance(0);
                    studentDAO.saveStudent(s);
                    break;
                case 2:
                    studentDAO.getAllStudents().forEach(st -> System.out.println(st.getStudentId() + " " + st.getName() + " " + st.getBalance()));
                    break;
                case 3:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    Student st = studentDAO.getStudent(id);
                    System.out.print("Enter new name: ");
                    st.setName(sc.next());
                    studentDAO.saveStudent(st);
                    break;
                case 4:
                    System.out.print("Enter ID: ");
                    studentDAO.deleteStudent(sc.nextInt());
                    break;
                case 5:
                    System.out.print("Enter ID and amount: ");
                    feeService.payFees(sc.nextInt(), sc.nextDouble());
                    break;
                case 6:
                    System.out.print("Enter ID and amount: ");
                    feeService.refundFees(sc.nextInt(), sc.nextDouble());
                    break;
            }
        }
        context.close();
    }
}