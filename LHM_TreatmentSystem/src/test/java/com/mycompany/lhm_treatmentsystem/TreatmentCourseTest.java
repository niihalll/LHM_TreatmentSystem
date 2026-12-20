package com.mycompany.lhm_treatmentsystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TreatmentCourseTest {

    private Patient createPatient() {
        return new Patient("P001", "Ahmed Khan", "0501234567");
    }

    private Practitioner createPractitioner() {
        return new Practitioner("PR001", "Dr. John Smith", "General Surgery");
    }

    @Test
    void newCourseStartsAsActive() {
        TreatmentCourse course = new TreatmentCourse(
                "TC001", createPatient(), createPractitioner(),
                "Surgical Treatment", 1700);

        assertEquals("Active", course.getStatus());
        assertEquals(1700, course.getEstimatedCost());
    }

    @Test
    void completeCourseUpdatesStatusAndCost() {
        TreatmentCourse course = new TreatmentCourse(
                "TC001", createPatient(), createPractitioner(),
                "Surgical Treatment", 1700);

        course.completeCourse(1800);

        assertEquals("Completed", course.getStatus());
        assertEquals(1800, course.getFinalCost());
    }

    @Test
    void completeCourseRejectsNegativeCost() {
        TreatmentCourse course = new TreatmentCourse(
                "TC001", createPatient(), createPractitioner(),
                "Surgical Treatment", 1700);

        assertThrows(IllegalArgumentException.class,
                () -> course.completeCourse(-100));
    }

    @Test
    void completedCourseCannotBeCompletedAgain() {
        TreatmentCourse course = new TreatmentCourse(
                "TC001", createPatient(), createPractitioner(),
                "Surgical Treatment", 1700);

        course.completeCourse(1800);

        assertThrows(IllegalStateException.class,
                () -> course.completeCourse(1900));
    }

    @Test
    void activeCourseCanBeCancelled() {
        TreatmentCourse course = new TreatmentCourse(
                "TC001", createPatient(), createPractitioner(),
                "Surgical Treatment", 1700);

        course.cancelCourse();

        assertEquals("Cancelled", course.getStatus());
    }

    @Test
    void cancelledCourseCannotBeCompleted() {
        TreatmentCourse course = new TreatmentCourse(
                "TC001", createPatient(), createPractitioner(),
                "Surgical Treatment", 1700);

        course.cancelCourse();

        assertThrows(IllegalStateException.class,
                () -> course.completeCourse(1800));
    }

    @Test
    void constructorRejectsNegativeEstimatedCost() {
        assertThrows(IllegalArgumentException.class,
                () -> new TreatmentCourse(
                        "TC001", createPatient(), createPractitioner(),
                        "Surgical Treatment", -100));
    }

    @Test
    void constructorRejectsNullPatient() {
        assertThrows(IllegalArgumentException.class,
                () -> new TreatmentCourse(
                        "TC001", null, createPractitioner(),
                        "Surgical Treatment", 1700));
    }
    @Test
void constructorRejectsNaNEstimatedCost() {
    assertThrows(IllegalArgumentException.class,
            () -> new TreatmentCourse(
                    "TC003",
                    createPatient(),
                    createPractitioner(),
                    "Medical Consultation",
                    Double.NaN));
}

@Test
void completeCourseRejectsInfiniteFinalCost() {
    TreatmentCourse course = new TreatmentCourse(
            "TC004",
            createPatient(),
            createPractitioner(),
            "Medical Consultation",
            500);

    assertThrows(IllegalArgumentException.class,
            () -> course.completeCourse(Double.POSITIVE_INFINITY));
}
}