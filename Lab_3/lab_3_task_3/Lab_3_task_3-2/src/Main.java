import java.util.ArrayList;
import java.util.Scanner;

interface Triad {
    void increaseByOne();
    void printValue();
}

class Date implements Triad {
    public int day;
    public int month;
    public int year;

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    @Override
    public void increaseByOne() {
        // Simple date increment (assuming 31 days per month for simplicity)
        day++;
        if (day > 31) {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }
    }

    @Override
    public void printValue() {
        System.out.println(day + "/" + month + "/" + year);
    }

    @Override
    public String toString() {
        return day + "/" + month + "/" + year;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Date)) return false;
        Date other = (Date) obj;
        return day == other.day && month == other.month && year == other.year;
    }
}

class Time implements Triad {
    public int hour;
    public int minute;
    public int second;

    public Time(int hour, int minute, int second) {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    @Override
    public void increaseByOne() {
        // Increment by one second
        second++;
        if (second >= 60) {
            second = 0;
            minute++;
            if (minute >= 60) {
                minute = 0;
                hour++;
                if (hour >= 24) {
                    hour = 0;
                }
            }
        }
    }

    @Override
    public void printValue() {
        System.out.printf("%02d:%02d:%02d\n", hour, minute, second);
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", hour, minute, second);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Time)) return false;
        Time other = (Time) obj;
        return hour == other.hour && minute == other.minute && second == other.second;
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
                duplicate = new Date(d.day, d.month, d.year);
            } else if (triad instanceof Time) {
                Time t = (Time) triad;
                duplicate = new Time(t.hour, t.minute, t.second);
            }
            if (duplicate != null) {
                System.out.println("Equals to duplicate: " + triad.equals(duplicate));
            }

            System.out.println("---");
        }

        scanner.close();
    }
}