//Problem 2: University with Faculties and Departments (Composition and Aggregation)

import java.util.*;

class University {
    String name;
    List<Department> departments = new ArrayList<>();
    List<Faculty> facultyMembers = new ArrayList<>();

    University(String name) {
        this.name = name;
    }

    void addDepartment(Department d) {
        departments.add(d);
    }

    void addFaculty(Faculty f) {
        facultyMembers.add(f);
    }

    void deleteUniversity() {
        System.out.println("Deleting University: " + name);
        departments.clear();  
        System.out.println("All Departments deleted!");
        
    }
}

class Department {
    String name;

    Department(String name) {
        this.name = name;
    }
}

class Faculty {
    String name;

    Faculty(String name) {
        this.name = name;
    }
}


public class UniWithFaculty {
    public static void main(String[] args) {

        University uni = new University("Chitkara University");

        Department d1 = new Department("Computer Science");
        Department d2 = new Department("Mechanical");

        uni.addDepartment(d1);
        uni.addDepartment(d2);

        Faculty f1 = new Faculty("Dr. Singh");
        Faculty f2 = new Faculty("Dr. Sharma");

        uni.addFaculty(f1);
        uni.addFaculty(f2);

        System.out.println("University, Departments, and Faculty added successfully!\n");

        uni.deleteUniversity();

        System.out.println("\nFaculty still exist independently:");
        System.out.println(f1.name);
        System.out.println(f2.name);
    }
}
