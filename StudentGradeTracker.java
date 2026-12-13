
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("     STUDENT GRADE TRACKER");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. Display Student Report");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter marks (0-100): ");
                    double marks = sc.nextDouble();

                    if (marks < 0 || marks > 100) {
                        System.out.println("Invalid marks! Enter between 0 and 100.");
                    } else {
                        students.add(new Student(name, marks));
                        System.out.println("Student added successfully!");
                    }
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No student records found!");
                        break;
                    }

                    double total = 0;
                    double highest = students.get(0).marks;
                    double lowest = students.get(0).marks;

                    System.out.println("\n========== STUDENT REPORT ==========");

                    for (Student s : students) {
                        System.out.println("Name: " + s.name);
                        System.out.println("Marks: " + s.marks);
                        System.out.println("-----------------------------------");

                        total += s.marks;

                        if (s.marks > highest) {
                            highest = s.marks;
                        }

                        if (s.marks < lowest) {
                            lowest = s.marks;
                        }
                    }

                    double average = total / students.size();

                    System.out.println("Total Students: " + students.size());
                    System.out.println("Average Marks: " + average);
                    System.out.println("Highest Marks: " + highest);
                    System.out.println("Lowest Marks: " + lowest);
                    System.out.println("===================================");
                    break;

                case 3:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 3);

        sc.close();
    }
}