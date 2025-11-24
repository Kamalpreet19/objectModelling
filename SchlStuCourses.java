//Problem 1: School and Students with Courses (Association and Aggregation)

import java.util.*;

class Course {
    private String courseName;
    private List<Student> enrolledStudents;

    public Course(String courseName) {
        this.courseName = courseName;
        this.enrolledStudents = new ArrayList<>();
    }

    public void addStudent(Student s) {
        enrolledStudents.add(s);
    }

    public void showEnrolledStudents() {
        System.out.println("Course: " + courseName + " | Enrolled Students:");
        for (Student s : enrolledStudents) {
            System.out.println("   - " + s.getName());
        }
    }

    public String getCourseName() {
        return courseName;
    }
}

class Student {
    private String name;
    private List<Course> courses;   

    public Student(String name) {
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public void enroll(Course c) {
        courses.add(c);   
        c.addStudent(this);  
    }

    public void showCourses() {
        System.out.println("Student: " + name + " | Enrolled Courses:");
        for (Course c : courses) {
            System.out.println("   - " + c.getCourseName());
        }
    }

    public String getName() {
        return name;
    }
}

class School {
    private String schoolName;
    private List<Student> students;   

    public School(String schoolName) {
        this.schoolName = schoolName;
        this.students = new ArrayList<>();
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public void showStudents() {
        System.out.println("\nSchool: " + schoolName + " | Students:");
        for (Student s : students) {
            System.out.println("   - " + s.getName());
        }
    }
}

public class SchlStuCourses {
    public static void main(String[] args) {

        School school = new School("Green Valley International School");

        Student s1 = new Student("Aman");
        Student s2 = new Student("Simran");
        Student s3 = new Student("Kamal");

        school.addStudent(s1);
        school.addStudent(s2);
        school.addStudent(s3);

        Course c1 = new Course("Mathematics");
        Course c2 = new Course("Computer Science");
        Course c3 = new Course("English");

        s1.enroll(c1);
        s1.enroll(c2);

        s2.enroll(c2);
        s2.enroll(c3);

        s3.enroll(c1);

        school.showStudents();

        System.out.println();
        s1.showCourses();
        s2.showCourses();
        s3.showCourses();

        System.out.println();
        c1.showEnrolledStudents();
        c2.showEnrolledStudents();
        c3.showEnrolledStudents();
    }
}
