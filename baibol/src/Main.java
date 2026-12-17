
import java.util.*;
import java.time.*;
import java.time.temporal.ChronoUnit;

// TASK 1 — Student Grades
class Student {
    String name;
    String surname;
    int grade;

    Student(String name, String surname, int grade) {
        this.name = name;
        this.surname = surname;
        this.grade = grade;
    }
}

// TASK 2 — Point Distance
class Point {
    double x, y;

    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    double distance(Point p) {
        return Math.sqrt(Math.pow(x - p.x, 2) + Math.pow(y - p.y, 2));
    }
}

// TASK 3 — Rectangle Area
class Rectangle {
    int width, height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    int area() {
        return width * height;
    }
}

// TASK 4 — Temperature Records
class Temperature {
    String city;
    int value;

    Temperature(String city, int value) {
        this.city = city;
        this.value = value;
    }

    int getTemperature() {
        return value;
    }

    public String toString() {
        return city + " " + value;
    }
}

// TASK 5 — Bank Account
class BankAccount {
    int accountNumber;
    int balance;

    BankAccount(int balance) {
        this.accountNumber = balance;
        this.balance = balance;
    }

    void deposit(int amount) {
        balance += amount;
    }

    void withdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
        }
    }
}

// TASK 6 — Circle Properties
class Circle {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double area() {
        return Math.PI * radius * radius;
    }

    double circumference() {
        return 2 * Math.PI * radius;
    }
}

// TASK 7 — Student Exam Records
class ExamStudent {
    String name;
    int mathScore;
    int physicsScore;
    int chemistryScore;

    ExamStudent(String name, int mathScore, int physicsScore, int chemistryScore) {
        this.name = name;
        this.mathScore = mathScore;
        this.physicsScore = physicsScore;
        this.chemistryScore = chemistryScore;
    }

    double average() {
        return (mathScore + physicsScore + chemistryScore) / 3.0;
    }

    boolean hasPassed() {
        return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
    }
}

// TASK 8 — Fraction Operations
class Fraction {
    int numerator;
    int denominator;

    Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    Fraction add(Fraction f) {
        int num = numerator * f.denominator + f.numerator * denominator;
        int den = denominator * f.denominator;

        int a = Math.abs(num);
        int b = Math.abs(den);

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        int gcd = a;

        num /= gcd;
        den /= gcd;

        if (den < 0) {
            num = -num;
            den = -den;
        }

        return new Fraction(num, den);
    }

    public String toString() {
        return numerator + "/" + denominator;
    }
}

// TASK 9 — Employee Salary
class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}

// TASK 10 — Library Book
class Book {
    String title;
    String author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String toString() {
        return title + " " + author + " " + year;
    }
}

// TASK 11 — Date Class
class Date implements Comparable<Date> {
    int day;
    int month;
    int year;

    Date(int day, int month, int year) {
        if (!isValid(day, month, year)) {
            throw new IllegalArgumentException("Invalid date");
        }

        this.day = day;
        this.month = month;
        this.year = year;
    }

    static boolean isValid(int d, int m, int y) {
        try {
            LocalDate.of(y, m, d);
            return y >= 1;
        } catch (DateTimeException e) {
            return false;
        }
    }

    boolean isValidDate() {
        return isValid(day, month, year);
    }

    void updateDate(int d, int m, int y) {
        if (isValid(d, m, y)) {
            day = d;
            month = m;
            year = y;
        } else {
            System.out.println("Invalid date");
        }
    }

    String getDayOfWeek() {
        return LocalDate.of(year, month, day).getDayOfWeek().toString();
    }

    long calculateDifference(Date otherDate) {
        LocalDate d1 = LocalDate.of(year, month, day);
        LocalDate d2 = LocalDate.of(
                otherDate.year, otherDate.month, otherDate.day
        );

        return Math.abs(ChronoUnit.DAYS.between(d1, d2));
    }

    void printDate() {
        System.out.println(
                LocalDate.of(year, month, day).format(
                        java.time.format.DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH)
                )
        );
    }

    public int compareTo(Date other) {
        if (year != other.year) return year - other.year;
        if (month != other.month) return month - other.month;
        return day - other.day;
    }
}

public class Main {

    // TASK 1 — Student Grades
    static void task1(Scanner in) {
        int n = in.nextInt();
        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            students[i] = new Student(in.next(), in.next(), in.nextInt());
        }

        for (Student s : students) {
            if (s.grade > 75) {
                System.out.println(s.name + " " + s.surname + " " + s.grade);
            }
        }
    }

    // TASK 2 — Point Distance
    static void task2(Scanner in) {
        Point p1 = new Point(in.nextDouble(), in.nextDouble());
        Point p2 = new Point(in.nextDouble(), in.nextDouble());

        System.out.printf("%.2f%n", p1.distance(p2));
    }

    // TASK 3 — Rectangle Area
    static void task3(Scanner in) {
        int n = in.nextInt();

        for (int i = 0; i < n; i++) {
            Rectangle r = new Rectangle(in.nextInt(), in.nextInt());
            System.out.println(r.area());
        }
    }

    // TASK 4 — Temperature Records
    static void task4(Scanner in) {
        int n = in.nextInt();
        ArrayList<Temperature> list = new ArrayList<>();

        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            Temperature t = new Temperature(in.next(), in.nextInt());
            list.add(t);

            if (t.getTemperature() > max) {
                max = t.getTemperature();
            }
        }

        for (Temperature t : list) {
            if (t.getTemperature() == max) {
                System.out.println(t);
            }
        }
    }

    // TASK 5 — Bank Account
    static void task5(Scanner in) {
        BankAccount account = new BankAccount(in.nextInt());

        while (in.hasNext()) {
            String operation = in.next();
            int amount = in.nextInt();

            if (operation.equals("deposit")) {
                account.deposit(amount);
            } else if (operation.equals("withdraw")) {
                account.withdraw(amount);
            }
        }

        System.out.println(account.balance);
    }

    // TASK 6 — Circle Properties
    static void task6(Scanner in) {
        int n = in.nextInt();

        for (int i = 0; i < n; i++) {
            Circle c = new Circle(in.nextDouble());

            System.out.printf("%.2f %.2f%n",
                    c.area(), c.circumference());
        }
    }

    // TASK 7 — Student Exam Records
    static void task7(Scanner in) {
        int n = in.nextInt();

        for (int i = 0; i < n; i++) {
            ExamStudent s = new ExamStudent(
                    in.next(),
                    in.nextInt(),
                    in.nextInt(),
                    in.nextInt()
            );

            if (s.hasPassed()) {
                System.out.println(s.name + " " + s.average());
            }
        }
    }

    // TASK 8 — Fraction Operations
    static void task8(Scanner in) {
        Fraction f1 = new Fraction(in.nextInt(), in.nextInt());
        Fraction f2 = new Fraction(in.nextInt(), in.nextInt());

        System.out.println(f1.add(f2));
    }

    // TASK 9 — Employee Salary
    static void task9(Scanner in) {
        int n = in.nextInt();
        Employee[] employees = new Employee[n];

        double sum = 0;

        for (int i = 0; i < n; i++) {
            employees[i] = new Employee(in.next(), in.nextInt());
            sum += employees[i].salary;
        }

        double average = sum / n;

        for (Employee e : employees) {
            if (e.salary > average) {
                System.out.println(e.name);
            }
        }
    }

    // TASK 10 — Library Book
    static void task10(Scanner in) {
        int n = in.nextInt();

        for (int i = 0; i < n; i++) {
            Book b = new Book(in.next(), in.next(), in.nextInt());

            if (b.year > 2000) {
                System.out.println(b);
            }
        }
    }

    // TASK 11 — Date Class
    static void task11(Scanner in) {
        try {
            Date d1 = new Date(29, 2, 2024);
            Date d2 = new Date(1, 1, 2023);

            System.out.println(d1.isValidDate());

            d1.updateDate(15, 3, 2024);

            d1.printDate();

            System.out.println(d1.getDayOfWeek());

            System.out.println(d1.calculateDifference(d2));

            ArrayList<Date> dates = new ArrayList<>();

            dates.add(d1);
            dates.add(d2);
            dates.add(new Date(10, 5, 2022));

            Collections.sort(dates);

            for (Date d : dates) {
                d.printDate();
            }

            try {
                Date invalid = new Date(29, 2, 2023);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid date");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // CHANGE THE NUMBER TO RUN ANOTHER TASK
        int task = 1;

        switch (task) {
            case 1:
                task1(in);
                break;
            case 2:
                task2(in);
                break;
            case 3:
                task3(in);
                break;
            case 4:
                task4(in);
                break;
            case 5:
                task5(in);
                break;
            case 6:
                task6(in);
                break;
            case 7:
                task7(in);
                break;
            case 8:
                task8(in);
                break;
            case 9:
                task9(in);
                break;
            case 10:
                task10(in);
                break;
            case 11:
                task11(in);
                break;
            default:
                System.out.println("Invalid task number");
        }

        in.close();
    }
}
