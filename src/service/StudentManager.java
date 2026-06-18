package service;

import exception.DuplicateStudentException;
import exception.StudentNotFoundException;
import model.Student;

import java.util.*;

public class StudentManager {

    private List<Student> students;
    private Set<Integer> rollNumbers;
    private Map<Integer, Student> studentMap;
    private Queue<Student> recentStudents;

    public StudentManager() {

        students = new ArrayList<>();

        rollNumbers = new HashSet<>();

        studentMap = new HashMap<>();

        recentStudents = new LinkedList<>();
    }

    // Add Student
    public void addStudent(Student student)
            throws DuplicateStudentException {

        if (rollNumbers.contains(student.getRollNo())) {

            throw new DuplicateStudentException(
                    "Roll Number already exists!"
            );
        }

        students.add(student);

        rollNumbers.add(student.getRollNo());

        studentMap.put(
                student.getRollNo(),
                student
        );

        System.out.println(
                "Student added successfully."
        );
    }

    // View All Students
    public void viewAllStudents() {

        if (students.isEmpty()) {

            System.out.println(
                    "No students available."
            );

            return;
        }

        for (Student student : students) {

            System.out.println(student);

            System.out.println(
                    "----------------------"
            );
        }
    }

    // Search Student
    public Student searchStudent(int rollNo)
            throws StudentNotFoundException {

        Student student =
                studentMap.get(rollNo);

        if (student == null) {

            throw new StudentNotFoundException(
                    "Student not found!"
            );
        }

        recentStudents.offer(student);

        return student;
    }

    // Update Student
    public void updateStudent(
            int rollNo,
            String newName,
            int newAge,
            String newCourse,
            double newMarks
    ) throws StudentNotFoundException {

        Student student =
                studentMap.get(rollNo);

        if (student == null) {

            throw new StudentNotFoundException(
                    "Student not found!"
            );
        }

        student.setName(newName);

        student.setAge(newAge);

        student.setCourse(newCourse);

        student.setMarks(newMarks);

        System.out.println(
                "Student updated successfully."
        );
    }

    // Delete Student
    public void deleteStudent(int rollNo)
            throws StudentNotFoundException {

        Student student =
                studentMap.get(rollNo);

        if (student == null) {

            throw new StudentNotFoundException(
                    "Student not found!"
            );
        }

        students.remove(student);

        rollNumbers.remove(rollNo);

        studentMap.remove(rollNo);

        System.out.println(
                "Student deleted successfully."
        );
    }

    // Recently Viewed Students
    public void viewRecentStudents() {

        if (recentStudents.isEmpty()) {

            System.out.println(
                    "No recently viewed students."
            );

            return;
        }

        System.out.println(
                "Recently Viewed Students:"
        );

        for (Student student : recentStudents) {

            System.out.println(
                    student.getName()
            );
        }
    }
}