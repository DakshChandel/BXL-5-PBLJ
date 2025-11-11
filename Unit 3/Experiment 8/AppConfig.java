import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@Configuration
public class AppConfig {
    @Bean
    public Course course() {
        return new Course("Java Programming");
    }

    @Bean
    public Student student() {
        return new Student(course());
    }
}

public class Course {
    private String courseName;

    public Course(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseName() {
        return courseName;
    }
}

public class Student {
    private Course course;

    public Student(Course course) {
        this.course = course;
    }

    public void displayStudentInfo() {
        System.out.println("Student is enrolled in: " + course.getCourseName());
    }
}

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Student student = context.getBean(Student.class);
        student.displayStudentInfo();
        context.close();
    }
}