import java.util.HashMap;
import java.util.Scanner;

class StudentMarksManager {

    static HashMap<String,Integer> students = new HashMap<>();
//add student
    public static void addStudents( String name,int marks) {

        if(students.containsKey(name)) {
            System.out.println("Name Already Exists!");
        } else {
            students.put(name,marks);
            System.out.println("Student Added Successfully!");
        }
    }
//search by marks
    public static void searchMarks(String name){
        if(students.containsKey(name)){
            System.out.println("Marks : "+students.get(name));
        }
        else{
            System.out.println("Student not found...!!");
        }
    }
// update marks
    public static void updatemarks(String name,int newmarks){
        if(students.containsKey(name)){
            students.put(name,newmarks);
            System.out.println("Marks updated");
        }
        else{
            System.out.println("Student not found...!!");
        }
    }
//remove student
    public static void removeStudent(String name){
        if(students.containsKey(name)){
            students.remove(name);
            System.out.println("Student removed...!!");
        }
        else{
            System.out.println("Student not found...!!");
        }
    }
//all students display
public static void displaystudents() {
    if(students.isEmpty()) {
        System.out.println("No Students Found");
        return;
    }
    for(String name : students.keySet()) {
        System.out.println(
                name + " -> " + students.get(name)
        );
    }
}


    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== Student Marks Manager =====");
            System.out.println("1. Add student and marks");
            System.out.println("2. Search marks by student");
            System.out.println("3. update marks");
            System.out.println("4. Remove student");
            System.out.println("5. display all students");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();
                    addStudents(name, marks);
                    break;

                case 2:
                    System.out.print("Enter Student Name: ");
                    String searchName = sc.nextLine();
                    searchMarks(searchName);
                    break;

                case 3:
                    System.out.print("Enter Student Name: ");
                    String updateName = sc.nextLine();
                    System.out.print("Enter New Marks: ");
                    int newmarks = sc.nextInt();
                    updatemarks(updateName, newmarks);
                    break;

                case 4:
                    System.out.print("Enter Student Name: ");
                    String removeName = sc.nextLine();
                    removeStudent(removeName);
                    break;

                case 5:
                    displaystudents();
                    break;

                case 6:
                    System.out.println("Program Closed");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }

    }
}