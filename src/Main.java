import exception.DuplicateStudentException;
import exception.StudentNotFoundException;
import model.Student;
import service.StudentManager;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManager manager = new StudentManager();

        int choice;

        do {

            System.out.println("\n===== STUDENT RECORD MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. View Recent Students");
            System.out.println("0. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter Roll No: ");
                        int rollNo = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();

                        Student student = new Student(
                                rollNo,
                                name,
                                age,
                                course,
                                marks
                        );

                        manager.addStudent(student);

                        break;

                    case 2:

                        manager.viewAllStudents();

                        break;

                    case 3:

                        System.out.print("Enter Roll No to Search: ");
                        int searchRoll = sc.nextInt();

                        Student foundStudent =
                                manager.searchStudent(searchRoll);

                        System.out.println(foundStudent);

                        break;

                    case 4:

                        System.out.print("Enter Roll No: ");
                        int updateRoll = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Age: ");
                        int newAge = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Course: ");
                        String newCourse = sc.nextLine();

                        System.out.print("Enter New Marks: ");
                        double newMarks = sc.nextDouble();

                        manager.updateStudent(
                                updateRoll,
                                newName,
                                newAge,
                                newCourse,
                                newMarks
                        );

                        break;

                    case 5:

                        System.out.print("Enter Roll No to Delete: ");
                        int deleteRoll = sc.nextInt();

                        manager.deleteStudent(deleteRoll);

                        break;

                    case 6:

                        manager.viewRecentStudents();

                        break;

                    case 0:

                        System.out.println("Thank You!");
                        break;

                    default:

                        System.out.println("Invalid Choice.");
                }

            } catch (DuplicateStudentException e) {

                System.out.println(e.getMessage());

            } catch (StudentNotFoundException e) {

                System.out.println(e.getMessage());

            } catch (Exception e) {

                System.out.println("Something went wrong.");
            }

        } while (choice != 0);

        sc.close();
    }
}