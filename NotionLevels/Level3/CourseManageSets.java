import java.util.HashSet;
import java.util.Scanner;

public class CourseManageSets{

    static HashSet<String> courses = new HashSet<>();
//ADD course
    public static void addCourse(String course) {

        if(courses.add(course)) {
            System.out.println("Course Added Successfully");
        } else {
            System.out.println("Course Already Exists");
        }
    }
//Remove course
    public static void removeCourse(String course) {

        if(courses.remove(course)) {
            System.out.println("Course Removed");
        } else {
            System.out.println("Course Not Found");
        }
    }
//Search course
    public static void searchCourse(String course) {

        if(courses.contains(course)) {
            System.out.println("Course Found");
        } else {
            System.out.println("Course Not Found");
        }
    }
//Display Course
    public static void displayCourses() {

        if(courses.isEmpty()) {
            System.out.println("No Courses Available");
            return;
        }

        System.out.println("\n----- Courses -----");

        for(String course : courses) {
            System.out.println(course);
        }
    }
//Count course
    public static void countCourses() {
        System.out.println("Total Courses: " + courses.size());
    }
//delete all courses
    public static void clearCourses() {
        courses.clear();
        System.out.println("All Courses Removed");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== Course Manager =====");
            System.out.println("1. Add Course");
            System.out.println("2. Remove Course");
            System.out.println("3. Search Course");
            System.out.println("4. Display Courses");
            System.out.println("5. Count Courses");
            System.out.println("6. Clear All Courses");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:
                    System.out.print("Enter Course Name: ");
                    String addCourse = sc.nextLine();

                    addCourse(addCourse);
                    break;

                case 2:
                    System.out.print("Enter Course Name: ");
                    String removeCourse = sc.nextLine();

                    removeCourse(removeCourse);
                    break;

                case 3:
                    System.out.print("Enter Course Name: ");
                    String searchCourse = sc.nextLine();

                    searchCourse(searchCourse);
                    break;

                case 4:
                    displayCourses();
                    break;

                case 5:
                    countCourses();
                    break;

                case 6:
                    clearCourses();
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