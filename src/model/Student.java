package model;

import java.time.LocalDateTime;

public class Student {

    private int rollNo;
    private String name;
    private int age;
    private String course;
    private double marks;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Student(int rollNo,
                   String name,
                   int age,
                   String course,
                   double marks) {

        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.course = course;
        this.marks = marks;

        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public double getMarks() {
        return marks;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setName(String name) {
        this.name = name;
        this.updatedAt = LocalDateTime.now();
    }

    public void setAge(int age) {
        this.age = age;
        this.updatedAt = LocalDateTime.now();
    }

    public void setCourse(String course) {
        this.course = course;
        this.updatedAt = LocalDateTime.now();
    }

    public void setMarks(double marks) {
        this.marks = marks;
        this.updatedAt = LocalDateTime.now();
    }

    @Override
    public String toString() {

        return "\nRoll No : " + rollNo +
                "\nName : " + name +
                "\nAge : " + age +
                "\nCourse : " + course +
                "\nMarks : " + marks +
                "\nCreated At : " + createdAt +
                "\nUpdated At : " + updatedAt;
    }
}