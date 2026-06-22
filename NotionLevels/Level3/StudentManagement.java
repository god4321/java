import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class StudentManagement {

    static ArrayList<Student> students = new ArrayList<>();

//ADD student
    public static void addStudent(int id, String name) {
        students.add(new Student(id, name));
        System.out.println("Student Added Successfully");
    }
// Display Students
    public static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Found");
            return;
        }

        System.out.println("\n----- Student List -----");

        for (Student s : students) {
            System.out.println("ID: " + s.id + " Name: " + s.name);
        }
    }
//Search Students by id
    public static void searchStudent(int id) {

        for (Student s : students) {

            if (s.id == id) {
                System.out.println("Student Found");
                System.out.println("ID: " + s.id + " Name: " + s.name);
                return;
            }
        }

        System.out.println("Student Not Found");
    }
//Update Student by id ..giving new name
    public static void updateStudent(int id, String newName) {

        for (Student s : students) {
            if (s.id == id) {
                s.name = newName;
                System.out.println("Student Updated");
                return;
            }
        }

        System.out.println("Student Not Found");
    }
//Remove student by id
    public static void removeStudent(int id) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).id == id) {

                String removedName = students.get(i).name;

                students.remove(i);

                System.out.println("Removed: " + removedName);
                return;
            }
        }

        System.out.println("Student Not Found");
    }
//Count Students
    public static void countStudents() {
        System.out.println("Total Students: " + students.size());
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Student Management =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Remove Student");
            System.out.println("6. Count Students");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    addStudent(id, name);
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    System.out.print("Enter ID to Search: ");
                    int searchId = sc.nextInt();

                    searchStudent(searchId);
                    break;

                case 4:
                    System.out.print("Enter ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    updateStudent(updateId, newName);
                    break;

                case 5:
                    System.out.print("Enter ID to Remove: ");
                    int removeId = sc.nextInt();

                    removeStudent(removeId);
                    break;

                case 6:
                    countStudents();
                    break;

                case 7:
                    System.out.println("Program Closed");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}