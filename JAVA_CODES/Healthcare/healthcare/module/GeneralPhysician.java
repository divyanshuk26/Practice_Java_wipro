package com.healthcare.module;
public class GeneralPhysician extends Doctor {

    public GeneralPhysician(String name) {
        super(name, "General physician");
    }

    public void diagnose(Patient patient) {
        System.out.println("Dr. " + name + " is diagnosing patient: " + patient.getName());
        System.out.println("Diagnosis: Treating general illness - " + patient.getIllness());
    }
}
