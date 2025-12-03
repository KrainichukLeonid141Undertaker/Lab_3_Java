import java.util.ArrayList;
import java.util.Scanner;

class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void show() {
        System.out.printf("Name: %s, Age: %d%n", name, age);
    }
}

class Student extends Person {
    private String group;
    private int course;

    public Student(String name, int age, String group, int course) {
        super(name, age);
        this.group = group;
        this.course = course;
    }

    @Override
    public void show() {
        super.show();
        System.out.printf("Group: %s, Course: %d%n", group, course);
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
        super.show();
        System.out.printf("Subject: %s, Experience: %d years%n", subject, experience);
    }
}

class HeadOfDepartment extends Teacher {
    private String department;

    public HeadOfDepartment(String name, int age, String subject, int experience, String department) {
        super(name, age, subject, experience);
        this.department = department;
    }

    @Override
    public void show() {
        super.show();
        System.out.printf("Department: %s%n", department);
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nAdd an object:");
            System.out.println("1. Student");
            System.out.println("2. Teacher");
            System.out.println("3. Head of Department");
            System.out.println("4. Finish adding");
            System.out.print("Enter choice (1-4): ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice == 4) {
                break;
            }

            System.out.print("Enter name: ");
            String name = scanner.nextLine();
            System.out.print("Enter age: ");
            int age = scanner.nextInt();
            scanner.nextLine(); // consume newline

            Person obj = null;
            if (choice == 1) {
                System.out.print("Enter group: ");
                String group = scanner.nextLine();
                System.out.print("Enter course: ");
                int course = scanner.nextInt();
                scanner.nextLine();
                obj = new Student(name, age, group, course);
            } else if (choice == 2) {
                System.out.print("Enter subject: ");
                String subject = scanner.nextLine();
                System.out.print("Enter experience (years): ");
                int experience = scanner.nextInt();
                scanner.nextLine();
                obj = new Teacher(name, age, subject, experience);
            } else if (choice == 3) {
                System.out.print("Enter subject: ");
                String subject = scanner.nextLine();
                System.out.print("Enter experience (years): ");
                int experience = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Enter department: ");
                String department = scanner.nextLine();
                obj = new HeadOfDepartment(name, age, subject, experience, department);
            } else {
                System.out.println("Invalid choice. Try again.");
                continue;
            }

            people.add(obj);
        }

        System.out.println("\nAll entered objects:");
        for (Person person : people) {
            person.show();
            System.out.println("---");
        }

        scanner.close();
    }
}