//Problem 3: Company and Departments (Composition)

import java.util.ArrayList;
import java.util.List;

class Employee {
    private String name;
    private String position;

    Employee(String name, String position) {
        this.name = name;
        this.position = position;
    }

    public void display() {
        System.out.println("        - " + name + " (" + position + ")");
    }
}

class Department {
    private String deptName;
    private List<Employee> employees;  

    Department(String deptName) {
        this.deptName = deptName;
        this.employees = new ArrayList<>();
    }

    public void addEmployee(String name, String position) {
        employees.add(new Employee(name, position));
    }

    public void display() {
        System.out.println("    Department: " + deptName);
        for (Employee emp : employees) {
            emp.display();
        }
    }

    public void clearEmployees() {
        employees.clear();
    }
}

class Company {
    private String companyName;
    private List<Department> departments;   

    Company(String companyName) {
        this.companyName = companyName;
        this.departments = new ArrayList<>();
    }

    public void addDepartment(Department d) {
        departments.add(d);
    }

    public void displayCompany() {
        System.out.println("Company: " + companyName);
        for (Department d : departments) {
            d.display();
        }
    }

    public void deleteCompany() {
        System.out.println("\nDeleting Company '" + companyName + "' ...");
        for (Department d : departments) {
            d.clearEmployees();   
        }
        departments.clear();       
        System.out.println("All Departments & Employees Removed!");
    }
}

public class CompositionExample {
    public static void main(String[] args) {

        Company company = new Company("Infosys Pvt Ltd");

        Department hr = new Department("Human Resources");
        hr.addEmployee("Aman", "HR Manager");
        hr.addEmployee("Preet", "Recruiter");

        Department it = new Department("IT Department");
        it.addEmployee("Kamal", "Software Engineer");
        it.addEmployee("Simran", "Backend Developer");

        company.addDepartment(hr);
        company.addDepartment(it);
        company.displayCompany();
        company.deleteCompany();
        company.displayCompany();
    }
}

