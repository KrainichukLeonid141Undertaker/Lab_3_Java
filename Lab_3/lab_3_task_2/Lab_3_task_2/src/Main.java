import java.util.ArrayList;
import java.util.Scanner;

abstract class Triad {
    protected int first;
    protected int second;
    protected int third;

    public abstract void increaseByOne();
    public abstract void printValue();
}

class Date extends Triad {
    public Date(int day, int month, int year) {
        this.first = day;
        this.second = month;
        this.third = year;
    }

    @Override
    public void increaseByOne() {
        // Simple date increment (assuming 31 days per month for simplicity)
        first++;
        if (first > 31) {
            first = 1;
            second++;
            if (second > 12) {
                second = 1;
                third++;
            }
        }
    }

    @Override
    public void printValue() {
        System.out.println(first + "/" + second + "/" + third);
    }

    @Override
    public String toString() {
        return first + "/" + second + "/" + third;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Date)) return false;
        Date other = (Date) obj;
        return first == other.first && second == other.second && third == other.third;
    }
}

class Time extends Triad {
    public Time(int hour, int minute, int second) {
        this.first = hour;
        this.second = minute;
        this.third = second;
    }

    @Override
    public void increaseByOne() {
        // Increment by one second
        third++;
        if (third >= 60) {
            third = 0;
            second++;
            if (second >= 60) {
                second = 0;
                first++;
                if (first >= 24) {
                    first = 0;
                }
            }
        }
    }

    @Override
    public void printValue() {
        System.out.printf("%02d:%02d:%02d\n", first, second, third);
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", first, second, third);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Time)) return false;
        Time other = (Time) obj;
        return first == other.first && second == other.second && third == other.third;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Triad> triads = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nAdd an object:");
            System.out.println("1. Date (day/month/year)");
            System.out.println("2. Time (hour:minute:second)");
            System.out.println("3. Finish adding");
            System.out.print("Enter choice (1-3): ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice == 3) {
                break;
            }

            Triad obj = null;
            if (choice == 1) {
                System.out.print("Enter day: ");
                int day = scanner.nextInt();
                System.out.print("Enter month: ");
                int month = scanner.nextInt();
                System.out.print("Enter year: ");
                int year = scanner.nextInt();
                scanner.nextLine();
                obj = new Date(day, month, year);
            } else if (choice == 2) {
                System.out.print("Enter hour: ");
                int hour = scanner.nextInt();
                System.out.print("Enter minute: ");
                int minute = scanner.nextInt();
                System.out.print("Enter second: ");
                int second = scanner.nextInt();
                scanner.nextLine();
                obj = new Time(hour, minute, second);
            } else {
                System.out.println("Invalid choice. Try again.");
                continue;
            }

            triads.add(obj);
        }

        // Illustrate methods
        System.out.println("\nAll entered objects:");
        for (Triad triad : triads) {
            System.out.print("Original: ");
            triad.printValue();
            System.out.println("toString: " + triad.toString());

            triad.increaseByOne();
            System.out.print("After increase by 1: ");
            triad.printValue();

            // To illustrate equals, create a duplicate and compare
            Triad duplicate = null;
            if (triad instanceof Date) {
                Date d = (Date) triad;
                duplicate = new Date(d.first, d.second, d.third);
            } else if (triad instanceof Time) {
                Time t = (Time) triad;
                duplicate = new Time(t.first, t.second, t.third);
            }
            if (duplicate != null) {
                System.out.println("Equals to duplicate: " + triad.equals(duplicate));
            }

            System.out.println("---");
        }

        scanner.close();
    }
}