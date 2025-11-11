package com.example.hibernate;

import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();

        Student s1 = new Student(1, "John Doe", 20);
        dao.addStudent(s1);

        Student s2 = dao.getStudent(1);
        System.out.println("Fetched: " + s2.getName());

        s2.setAge(21);
        dao.updateStudent(s2);

        List<Student> list = dao.getAllStudents();
        for (Student s : list)
            System.out.println(s.getId() + " " + s.getName() + " " + s.getAge());

        dao.deleteStudent(1);
    }
}
