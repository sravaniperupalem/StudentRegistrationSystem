import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private String email;
    private String course;

    public Student(int id, String name, String email, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }

    public void setCourse(String course) {
        this.course = course;
    }
}

public class StudentRegistrationSystem {
    private final List<Student> students = new ArrayList<>();

    // CREATE
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("✅ Student added successfully!");
    }

    // READ
    public void getStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }

        for (Student student : students) {
            System.out.println("ID: " + student.getId() +
                               ", Name: " + student.getName() +
                               ", Email: " + student.getEmail() +
                               ", Course: " + student.getCourse());
        }
    }

    // UPDATE
    public void updateStudent(int id, String newCourse) {
        for (Student student : students) {
            if (student.getId() == id) {
                student.setCourse(newCourse);
                System.out.println("✅ Student updated successfully!");
                return;
            }
        }
        System.out.println("⚠️ No student found with ID " + id);
    }

    // DELETE
    public void deleteStudent(int id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                students.remove(i);
                System.out.println("✅ Student deleted successfully!");
                return;
            }
        }
        System.out.println("⚠️ No student found with ID " + id);
    }

    // MAIN MENU
    public static void main(String[] args) {
        StudentRegistrationSystem system = new StudentRegistrationSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Student Registration System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student Course");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            if (!sc.hasNextInt()) {
                sc.nextLine();
                System.out.println("⚠️ Invalid input. Please enter a number.");
                continue;
            }

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    system.addStudent(new Student(id, name, email, course));
                    break;
                case 2:
                    system.getStudents();
                    break;
                case 3:
                    System.out.print("Enter Student ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new Course: ");
                    String newCourse = sc.nextLine();
                    system.updateStudent(updateId, newCourse);
                    break;
                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = sc.nextInt();
                    system.deleteStudent(deleteId);
                    break;
                case 5:
                    System.out.println("👋 Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("⚠️ Invalid choice, try again.");
            }
        }
    }
}
