import java.util.ArrayList;

public class Tracker {
    public static void main(String[] args) {

        class Course {
            String name;

            Course(String name) {
                this.name = name;
            }

            void display() {
                System.out.println(name);
            }
        }

        ArrayList<Course> courses = new ArrayList<>();

        courses.add(new Course("Java"));
        courses.add(new Course("AI/ML"));
        courses.add(new Course("Cyber Security"));

        courses.removeIf(course -> course.name.equals("Java"));

        for(Course c : courses) {
            c.display();
        }
    }
}