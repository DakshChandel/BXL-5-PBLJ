import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }
}

public class FS{
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Alice", 85),
                new Student("Bob", 60),
                new Student("Charlie", 90),
                new Student("David", 72),
                new Student("Eva", 88)
        );

        students.stream()
                .filter(student -> student.getMarks() > 75)
                .sorted(Comparator.comparingInt(Student::getMarks)) 
                .map(Student::getName) 
                .forEach(System.out::println); 
    }
}