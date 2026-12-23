class Student {
    void display(String name) {
        System.out.println("Student Name: " + name);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student();

        s.display("Samiksha");
    }
}