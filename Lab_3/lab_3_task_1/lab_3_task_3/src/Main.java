import java.util.Scanner;

abstract class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract void show();
}

class Student extends Person {
    private String studentId;
    private int course;

    public Student(String name, int age, String studentId, int course) {
        super(name, age);
        this.studentId = studentId;
        this.course = course;
    }

    @Override
    public void show() {
        System.out.println("Student: Name = " + name + ", Age = " + age + ", Student ID = " + studentId + ", Course = " + course);
    }
}

class Teacher extends Person {
    private String subject;
    private int experience;

    public Teacher(String name, int age, String subject, int experience) {
        super(name, age);
        this.subject = subject;
        this.experience = experience;
    }

    @Override
    public void show() {
        System.out.println("Teacher: Name = " + name + ", Age = " + age + ", Subject = " + subject + ", Experience = " + experience + " years");
    }
}

class HeadOfDepartment extends Teacher {
    private String department;

    public HeadOfDepartment(String name, int age, String subject, int experience, String department) {
        super(name, age, subject, experience);
        this.department = department;
    }

    @Override
    public void     show() {
        System.out.println("Head of Department: Name = " + name + ", Age = " + age + ", Subject = " + subject + ", Experience = " + experience + " years, Department = " + department);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of persons: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Person[] persons = new Person[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter type (1 - Student, 2 - Teacher, 3 - Head of Department): ");
            int type = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            System.out.print("Enter name: ");
            String name = scanner.nextLine();

            System.out.print("Enter age: ");
            int age = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (type == 1) {
                System.out.print("Enter student ID: ");
                String studentId = scanner.nextLine();

                System.out.print("Enter course: ");
                int course = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                persons[i] = new Student(name, age, studentId, course);
            } else if (type == 2) {
                System.out.print("Enter subject: ");
                String subject = scanner.nextLine();

                System.out.print("Enter experience (years): ");
                int experience = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                persons[i] = new Teacher(name, age, subject, experience);
            } else if (type == 3) {
                System.out.print("Enter subject: ");
                String subject = scanner.nextLine();

                System.out.print("Enter experience (years): ");
                int experience = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                System.out.print("Enter department: ");
                String department = scanner.nextLine();

                persons[i] = new HeadOfDepartment(name, age, subject, experience, department);
            } else {
                System.out.println("Invalid type. Skipping.");
                i--; // Retry this index
            }
        }

        System.out.println("\nPrinting all persons:");
        for (Person person : persons) {
            if (person != null) {
                person.show();
            }
        }

        scanner.close();
    }
}