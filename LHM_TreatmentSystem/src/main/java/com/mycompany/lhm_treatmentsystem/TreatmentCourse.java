
package com.mycompany.lhm_treatmentsystem;

import java.time.LocalDate;

public class TreatmentCourse {

    private String courseId;
    private Patient patient;
    private Practitioner practitioner;
    private String treatmentDescription;
    private double estimatedCost;
    private double finalCost;
    private LocalDate startDate;
    private LocalDate completionDate;
    private String status;

    public TreatmentCourse(String courseId, Patient patient,
            Practitioner practitioner, String treatmentDescription,
            double estimatedCost) {

        if (courseId == null || courseId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Course ID cannot be empty.");
        }

        if (patient == null) {
            throw new IllegalArgumentException(
                    "A treatment course must have a patient.");
        }

        if (treatmentDescription == null ||
                treatmentDescription.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Treatment description cannot be empty.");
        }

        if (!Double.isFinite(estimatedCost) || estimatedCost < 0) {
            throw new IllegalArgumentException(
                    "Estimated cost must be a valid non-negative number.");
        }

        this.courseId = courseId;
        this.patient = patient;
        this.practitioner = practitioner;
        this.treatmentDescription = treatmentDescription;
        this.estimatedCost = estimatedCost;
        this.startDate = LocalDate.now();
        this.status = "Active";
    }

    public String getCourseId() {
        return courseId;
    }

    public Patient getPatient() {
        return patient;
    }

    public Practitioner getPractitioner() {
        return practitioner;
    }

    public double getEstimatedCost() {
        return estimatedCost;
    }

    public double getFinalCost() {
        return finalCost;
    }

    public String getStatus() {
        return status;
    }

    public void assignPractitioner(Practitioner practitioner) {
        if (!status.equals("Active")) {
            throw new IllegalStateException(
                    "Practitioners can only be assigned to active courses.");
        }

        this.practitioner = practitioner;
    }

    public void completeCourse(double finalCost) {

        if (!status.equals("Active")) {
            throw new IllegalStateException(
                    "Only active treatment courses can be completed.");
        }

        if (practitioner == null) {
            throw new IllegalStateException(
                    "A practitioner must be assigned before completing a course.");
        }

        if (!Double.isFinite(finalCost) || finalCost < 0) {
            throw new IllegalArgumentException(
                    "Final cost must be a valid non-negative number.");
        }

        this.finalCost = finalCost;
        this.completionDate = LocalDate.now();
        this.status = "Completed";
    }

    public void cancelCourse() {

        if (!status.equals("Active")) {
            throw new IllegalStateException(
                    "Only active treatment courses can be cancelled.");
        }

        this.status = "Cancelled";
    }

    public void displayCourseDetails() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Patient: " + patient.getFullName());
        System.out.println("Practitioner: " +
                (practitioner == null ? "Not assigned" : practitioner.getFullName()));
        System.out.println("Treatment: " + treatmentDescription);
        System.out.println("Estimated Cost: " + estimatedCost);
        System.out.println("Final Cost: " + finalCost);
        System.out.println("Start Date: " + startDate);
        System.out.println("Completion Date: " + completionDate);
        System.out.println("Status: " + status);
    }
}
