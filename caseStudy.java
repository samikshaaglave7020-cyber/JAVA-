
import java.util.ArrayList;
import java.util.Scanner;

// User-defined exception
class InvalidMarksException extends Exception {
    InvalidMarksException(String message) {
        super(message);
    }
}

// Student class
class Student {
    int id;
    String name;
    int[] marks = new int[5];
    int total;
    double percentage;

    // Constructor
    Student(int id, String name, int[] marks)
            throws InvalidMarksException {
        this.id = id;
        this.name = name;

        for (int i = 0; i < 5; i++) {
            if (marks[i] < 0 || marks[i] > 100) {
                throw new InvalidMarksException(
                    "Marks must be between 0 and 100."
                );
            }

            this.marks[i] = marks[i];
            total += marks[i];
        }

        percentage = total / 5.0;
    }

    // Display student result
    void display() {
        System.out.println("\nStudent ID: " + id);
        System.out.println("Student Name: " + name);

        System.out.println("Subject Marks:");
        for (int i = 0; i < 5; i++) {
            System.out.println(
                "Subject " + (i + 1) + ": " + marks[i]
            );
        }

        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");

        if (percentage >= 40) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
    }
}

// Main class
public class StudentResultManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Store multiple student records
        ArrayList<Student> students = new ArrayList<>();

        try {
            System.out.print("Enter number of students: ");
            int n = Integer.parseInt(sc.nextLine());

            if (n <= 0) {
                throw new IllegalArgumentException(
                    "Number of students must be positive."
                );
            }

            for (int i = 0; i < n; i++) {
                System.out.println("\nEnter details of Student "
                                   + (i + 1));

                System.out.print("Enter Student ID: ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();

                int[] marks = new int[5];

                for (int j = 0; j < 5; j++) {
                    System.out.print(
                        "Enter marks for Subject " + (j + 1) + ": "
                    );
                    marks[j] = Integer.parseInt(sc.nextLine());
                }

                try {
                    Student s = new Student(id, name, marks);
                    students.add(s);
                    System.out.println(
                        "Student record added successfully."
                    );
                } catch (InvalidMarksException e) {
                    System.out.println("Invalid Marks: "
                                       + e.getMessage());
                    System.out.println(
                        "This student's record was not added."
                    );
                }
            }

            // Display all valid student records
            System.out.println("\n===== STUDENT RESULTS =====");

            if (students.isEmpty()) {
                System.out.println("No valid student records found.");
            } else {
                for (Student s : students) {
                    s.display();
                    System.out.println("----------------------");
                }
            }

        } catch (NumberFormatException e) {
            System.out.println(
                "Error: Please enter numbers in numeric fields."
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Input Error: " + e.getMessage());
        } finally {
            sc.close();
            System.out.println("\nProgram terminated.");
        }
    }
}
