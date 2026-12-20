package com.mycompany.lhm_treatmentsystem;

public class Practitioner {

    private String practitionerId;
    private String fullName;
    private String specialization;

    public Practitioner(String practitionerId, String fullName, String specialization) {
        this.practitionerId = practitionerId;
        this.fullName = fullName;
        this.specialization = specialization;
    }

    public String getPractitionerId() {
        return practitionerId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void displayPractitionerDetails() {
        System.out.println("Practitioner ID: " + practitionerId);
        System.out.println("Practitioner Name: " + fullName);
        System.out.println("Specialization: " + specialization);
    }
}
