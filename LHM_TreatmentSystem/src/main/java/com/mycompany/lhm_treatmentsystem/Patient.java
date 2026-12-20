package com.mycompany.lhm_treatmentsystem;

public class Patient {

    private String patientId;
    private String fullName;
    private String contactNumber;

    public Patient(String patientId, String fullName, String contactNumber) {
        this.patientId = patientId;
        this.fullName = fullName;
        this.contactNumber = contactNumber;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void updateContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void displayPatientDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + fullName);
        System.out.println("Contact Number: " + contactNumber);
    }
}
