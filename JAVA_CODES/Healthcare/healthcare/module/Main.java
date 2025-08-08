package com.healthcare.module;

public class Main {
    public static void main(String[] args) {
        PatientServiceImp service = new PatientServiceImp();

        Patient p1 = new Patient(1, "Sanjay", 25, "Fever");
        Patient p2 = new Patient(2, "Sanjana", 60, "Cough");

        service.registerPatient(p1);
        service.registerPatient(p2);

        System.out.println("\n Patient Details ");
        service.showAllPatients();

        Doctor doctor = new GeneralPhysician("Sharma");

        System.out.println("\n Diagnosis");
        doctor.diagnose(p1);
        System.out.println();

        doctor.diagnose(p2);
        System.out.println();

    }
}
