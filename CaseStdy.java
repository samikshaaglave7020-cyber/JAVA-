import java.util.*;

class InvalidMarksException extends Exception {
    InvalidMarksException(String msg) {
        super(msg);
    }
}

class Student {
    int id, total = 0;
    String name;
    int[] marks;
    double per;

    Student(String name, int id, int[] marks)
            throws InvalidMarksException {
        for (int m : marks) {
            if (m < 0 || m > 100)
                throw new InvalidMarksException("Invalid marks!");
            total += m;
        }
        this.name = name;
        this.id = id;
        this.marks = marks;
        per = total / 6.0;
    }

void display() {
    System.out.println("\nName: " + name);

    for (int m : marks) {
        if (m < 35) {
            System.out.println("Result: FAIL");
            return;
        }
    }

    System.out.println("ID: " + id);
    System.out.println("Total: " + total);
    System.out.println("Percentage: " + per + "%");
    System.out.println("Result: PASS");
}


}

public class StudentResultManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();

        try {
            System.out.print("Enter number of students: ");
            int n = sc.nextInt();

            for (int i = 0; i < n; i++) {
                System.out.println("\nEnter student " + (i + 1) + " details:");
                System.out.print("Enter name: ");
                String name = sc.next();

                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                int[] m = new int[6];
                for (int j = 0; j < 6; j++) {
                    System.out.print("Enter marks of subject " + (j + 1) + ": ");
                    m[j] = sc.nextInt();
                }

                try {
                    list.add(new Student(name, id, m));
                } catch (InvalidMarksException e) {
                    System.out.println(e.getMessage());
                }
            }

            System.out.println("\n--- STUDENT RESULTS ---");
            for (Student s : list)
                s.display();

        } catch (InputMismatchException e) {
            System.out.println("Please enter valid numeric input!");
        } finally {
            sc.close();
        }
    }
}
