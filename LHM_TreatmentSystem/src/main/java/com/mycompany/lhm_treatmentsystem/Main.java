package com.mycompany.lhm_treatmentsystem;

public class Main {

    public static void main(String[] args) {

        // Create a patient
        Patient patient = new Patient(
                "P001", "Ahmed Khan", "0501234567");

        // Create a practitioner
        Practitioner practitioner = new Practitioner(
                "PR001", "Dr. John Smith", "General Surgery");

        // Create medical history
        MedicalHistory history = new MedicalHistory();
        history.addCondition("High Blood Pressure");
        history.addAllergy("Penicillin");

        // Display patient information
        System.out.println("===== PATIENT DETAILS =====");
        patient.displayPatientDetails();

        System.out.println("\n===== MEDICAL HISTORY =====");
        history.displayMedicalHistory();

        // Create a medical treatment service
        TreatmentService service =
                new MedicalTreatmentService("Surgical Treatment", 200);

        // Calculate treatment cost
        double estimatedCost = service.calculateCost(1500);

        // Create a treatment course
        TreatmentCourse course = new TreatmentCourse(
                "TC001",
                patient,
                practitioner,
                service.getServiceName(),
                estimatedCost
        );

        // Manage treatment courses
        TreatmentCourseManagementSystem system =
                new TreatmentCourseManagementSystem();

        system.addTreatmentCourse(course);
        course.completeCourse(1800);

        // Display treatment course
        System.out.println("\n===== TREATMENT COURSE =====");
        system.displayAllTreatmentCourses();

        System.out.println("Total Courses: "
                + system.getTotalTreatmentCourses());
    }
}
