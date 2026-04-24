import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<Student>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Marks by ID");
            System.out.println("5. Delete Student by ID");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Student Marks: ");
                    double marks = Double.parseDouble(sc.nextLine());

                    addStudent(students, id, name, marks);
                    break;

                case 2:
                    printStudent(students);
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int searchId = Integer.parseInt(sc.nextLine());
                    searchStudent(students, searchId);
                    break;

                case 4:
                    System.out.print("Enter ID to update: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter new marks: ");
                    double newMarks = Double.parseDouble(sc.nextLine());

                    updateStudent(students, updateId, newMarks);
                    break;

                case 5:
                    System.out.print("Enter ID to delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    deleteStudent(students, deleteId);
                    break;

                case 6:
                    System.out.println("Thankyou visit again...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void addStudent(ArrayList<Student> list, int id, String name, double marks) {
        Student s = new Student(id, name, marks);
        list.add(s);
        System.out.println("Student added!");
    }

    public static void searchStudent(ArrayList<Student> list, int id) {
        for (Student s : list) {
            if (s.getId() == id) {
                System.out.println("Student found: " + s);
                return;
            }
        }
        System.out.println("Student not found!!");
    }

    public static void deleteStudent(ArrayList<Student> list, int id) {
        for (int i = 0; i < list.size(); i++) {
            Student s = list.get(i);
            if (s.getId() == id) {
                list.remove(i);
                System.out.println("Record deleted Successfully: " + s);
                return;
            }
        }
        System.out.println("Student not found");
    }

    public static void updateStudent(ArrayList<Student> list, int id, double newMarks) {
        for (Student s : list) {
            if (s.getId() == id) {
                s.setMarks(newMarks);
                System.out.println("Student updated: " + s);
                return;
            }
        }
        System.out.println("Student not found!!");
    }

    public static void printStudent(ArrayList<Student> list) {
        if (list.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : list) {
            System.out.println(s);
        }
    }
}
