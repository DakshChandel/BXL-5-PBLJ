import java.util.*;
import java.util.stream.*;
import java.util.function.*;
import java.util.Comparator;
import java.util.Map;

class Employee {
    String name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String toString() {
        return name + " - " + age + " - $" + salary;
    }
}

class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return name + " - " + marks;
    }
}

class Product {
    String name;
    double price;
    String category;

    Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String toString() {
        return name + " - " + category + " - $" + price;
    }
}

public class LambdaStreamDemo {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee("Alice", 30, 50000),
            new Employee("Bob", 25, 60000),
            new Employee("Charlie", 28, 55000),
            new Employee("David", 35, 70000)
        );

        System.out.println("Sorted by Name:");
        employees.stream()
            .sorted(Comparator.comparing(emp -> emp.name))
            .forEach(System.out::println);

        System.out.println("\nSorted by Age:");
        employees.stream()
            .sorted(Comparator.comparingInt(emp -> emp.age))
            .forEach(System.out::println);

        System.out.println("\nSorted by Salary (Descending):");
        employees.stream()
            .sorted((e1, e2) -> Double.compare(e2.salary, e1.salary))
            .forEach(System.out::println);

        List<Student> students = Arrays.asList(
            new Student("John", 82),
            new Student("Emma", 74),
            new Student("Lucas", 90),
            new Student("Olivia", 67),
            new Student("Sophia", 78)
        );

        System.out.println("\nStudents with marks > 75 sorted by marks:");
        students.stream()
            .filter(s -> s.marks > 75)
            .sorted(Comparator.comparingDouble(s -> s.marks))
            .map(s -> s.name)
            .forEach(System.out::println);

        List<Product> products = Arrays.asList(
            new Product("Laptop", 1200, "Electronics"),
            new Product("Phone", 800, "Electronics"),
            new Product("Shirt", 40, "Clothing"),
            new Product("Jeans", 60, "Clothing"),
            new Product("Blender", 100, "Home Appliances"),
            new Product("Microwave", 150, "Home Appliances")
        );

        System.out.println("\nGrouped by Category:");
        Map<String, List<Product>> groupedByCategory = products.stream()
            .collect(Collectors.groupingBy(p -> p.category));
        groupedByCategory.forEach((category, items) -> {
            System.out.println(category);
            items.forEach(System.out::println);
        });

        System.out.println("\nMost Expensive Product in Each Category:");
        Map<String, Optional<Product>> maxByCategory = products.stream()
            .collect(Collectors.groupingBy(p -> p.category, Collectors.maxBy(Comparator.comparingDouble(p -> p.price))));
        maxByCategory.forEach((category, product) -> {
            System.out.println(category + " -> " + product.orElse(null));
        });

        double averagePrice = products.stream()
            .collect(Collectors.averagingDouble(p -> p.price));
        System.out.println("\nAverage Price of All Products: $" + averagePrice);
    }
}