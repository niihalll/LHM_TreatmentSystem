package com.mycompany.lhm_treatmentsystem;

import java.util.ArrayList;
import java.util.List;

public class MedicalHistory {

    private List<String> previousConditions;
    private List<String> allergies;

    public MedicalHistory() {
        previousConditions = new ArrayList<>();
        allergies = new ArrayList<>();
    }

    public void addCondition(String condition) {
        previousConditions.add(condition);
    }

    public void addAllergy(String allergy) {
        allergies.add(allergy);
    }

    public List<String> getPreviousConditions() {
        return new ArrayList<>(previousConditions);
    }

    public List<String> getAllergies() {
        return new ArrayList<>(allergies);
    }

    public void displayMedicalHistory() {
        System.out.println("Previous Conditions: " + previousConditions);
        System.out.println("Allergies: " + allergies);
    }
}
