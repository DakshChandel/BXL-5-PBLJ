import javax.persistence.*;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

<?xml version="1.0" encoding="UTF-8"?>
<hibernate-configuration>
    <session-factory>
        <property name="hibernate.dialect">org.hibernate.dialect.MySQLDialect</property>
        <property name="hibernate.hbm2ddl.auto">update</property>
        <property name="hibernate.show_sql">true</property>
        <property name="hibernate.connection.url">jdbc:mysql://localhost:3306/yourdb</property>
        <property name="hibernate.connection.username">root</property>
        <property name="hibernate.connection.password">password</property>
    </session-factory>
</hibernate-configuration>

public class HibernateUtil {
    private static SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        return new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Student.class).buildSessionFactory();
    }

    public static Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    public static void closeSessionFactory() {
        sessionFactory.close();
    }
}

public class StudentDAO {
    public void createStudent(Student student) {
        Session session = HibernateUtil.getSession();
        session.beginTransaction();
        session.save(student);
        session.getTransaction().commit();
    }

    public Student getStudent(int id) {
        Session session = HibernateUtil.getSession();
        session.beginTransaction();
        Student student = session.get(Student.class, id);
        session.getTransaction().commit();
        return student;
    }

    public void updateStudent(Student student) {
        Session session = HibernateUtil.getSession();
        session.beginTransaction();
        session.update(student);
        session.getTransaction().commit();
    }

    public void deleteStudent(int id) {
        Session session = HibernateUtil.getSession();
        session.beginTransaction();
        Student student = session.get(Student.class, id);
        session.delete(student);
        session.getTransaction().commit();
    }
}

public class Main {
    public static void main(String[] args) {
        StudentDAO studentDAO = new StudentDAO();

        Student student = new Student();
        student.setName("John Doe");
        studentDAO.createStudent(student);

        Student retrievedStudent = studentDAO.getStudent(student.getId());
        System.out.println(retrievedStudent.getName());

        student.setName("Jane Doe");
        studentDAO.updateStudent(student);

        studentDAO.deleteStudent(student.getId());

        HibernateUtil.closeSessionFactory();
    }
}