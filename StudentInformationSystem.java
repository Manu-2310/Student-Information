import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Class to represent a Student
class Student {
    private String name;
    private int age;
    private String grade;

    public Student(String name, int age, String grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGrade() { return grade; }
}

// Main class
public class StudentInformationSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        System.out.println("=============================================");
        System.out.println("       STUDENT INFORMATION SYSTEM (Java)     ");
        System.out.println("=============================================");

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            // ✅ Read choice carefully and handle newline
            int choice;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // clear leftover newline
            } else {
                System.out.println("❌ Please enter a valid number!");
                scanner.nextLine(); // clear invalid input
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Student Age: ");
                    int age;
                    while (!scanner.hasNextInt()) {
                        System.out.println("❌ Invalid age. Enter a number:");
                        scanner.nextLine();
                    }
                    age = scanner.nextInt();
                    scanner.nextLine(); // consume newline

                    System.out.print("Enter Student Grade: ");
                    String grade = scanner.nextLine();

                    students.add(new Student(name, age, grade));
                    System.out.println("✅ Student added successfully!");
                }

                case 2 -> {
                    if (students.isEmpty()) {
                        System.out.println("⚠ No students available! Add some first.");
                    } else {
                        System.out.println("\n---------------------------------------------------");
                        System.out.printf("%-5s %-20s %-10s %-10s\n", "No.", "Name", "Age", "Grade");
                        System.out.println("---------------------------------------------------");
                        int i = 1;
                        for (Student s : students) {
                            System.out.printf("%-5d %-20s %-10d %-10s\n", i++, s.getName(), s.getAge(), s.getGrade());
                        }
                        System.out.println("---------------------------------------------------");
                    }
                }

                case 3 -> {
                    System.out.println("👋 Exiting... Thank you!");
                    scanner.close();
                    return;
                }

                default -> System.out.println("❌ Invalid choice! Please enter 1, 2, or 3.");
            }
        }
    }
}

