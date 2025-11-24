//Problem 3: Hospital, Doctors, and Patients (Association and Communication)

import java.util.*;

class Doctor {
    String name;
    List<Patient> patients = new ArrayList<>();

    Doctor(String name) {
        this.name = name;
    }

    void consult(Patient p) {
        patients.add(p);
        p.doctors.add(this);

        System.out.println("Consultation Happened: Dr. " + name +
                " consulted Patient " + p.name);
    }
}

class Patient {
    String name;
    List<Doctor> doctors = new ArrayList<>();

    Patient(String name) {
        this.name = name;
    }
}

class Hospital {
    String name;
    List<Doctor> doctors = new ArrayList<>();
    List<Patient> patients = new ArrayList<>();

    Hospital(String name) {
        this.name = name;
    }

    void addDoctor(Doctor d) {
        doctors.add(d);
    }

    void addPatient(Patient p) {
        patients.add(p);
    }
}

public class HospitalPatient {
    public static void main(String[] args) {

        Hospital h = new Hospital("City Hospital");

        Doctor d1 = new Doctor("Sharma");
        Doctor d2 = new Doctor("Verma");

        Patient p1 = new Patient("Neena");
        Patient p2 = new Patient("Simran");

        h.addDoctor(d1);
        h.addDoctor(d2);
        h.addPatient(p1);
        h.addPatient(p2);

        d1.consult(p1); 
        d1.consult(p2); 
        d2.consult(p1); 
    }
}
