package com.healthcare.module;

public class PatientServiceImp implements PatientService {
    private Patient[] patients = new Patient[100];
    private int count = 0;

    public void registerPatient(Patient patient) {
        if (count < patients.length) {
            patients[count] = patient;
            count++;
        } else {
            System.out.println("Patient list is full.");
        }
    }

    public void showAllPatients() {
        for (int i = 0; i < count; i++) {
            patients[i].showDetails();
        }
    }
}
