package com.mycompany.lhm_treatmentsystem;

import java.util.ArrayList;
import java.util.List;

public class TreatmentCourseManagementSystem {

    private List<TreatmentCourse> treatmentCourses;

    public TreatmentCourseManagementSystem() {
        treatmentCourses = new ArrayList<>();
    }

    public void addTreatmentCourse(TreatmentCourse course) {
        if (course == null) {
            throw new IllegalArgumentException("Treatment course cannot be null.");
        }

        treatmentCourses.add(course);
    }

    public TreatmentCourse findTreatmentCourse(String courseId) {
        for (TreatmentCourse course : treatmentCourses) {
            if (course.getCourseId().equals(courseId)) {
                return course;
            }
        }

        return null;
    }

    public void displayAllTreatmentCourses() {
        if (treatmentCourses.isEmpty()) {
            System.out.println("No treatment courses found.");
            return;
        }

        for (TreatmentCourse course : treatmentCourses) {
            course.displayCourseDetails();
            System.out.println("-------------------------");
        }
    }

    public int getTotalTreatmentCourses() {
        return treatmentCourses.size();
    }
}
