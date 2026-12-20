package com.mycompany.lhm_treatmentsystem;

public class MedicalTreatmentService implements TreatmentService {

    private String serviceName;
    private double additionalCharge;

    public MedicalTreatmentService(String serviceName, double additionalCharge) {
        this.serviceName = serviceName;
        this.additionalCharge = additionalCharge;
    }

    @Override
    public String getServiceName() {
        return serviceName;
    }

    @Override
    public double calculateCost(double baseCost) {
        if (baseCost < 0 || additionalCharge < 0) {
            throw new IllegalArgumentException("Costs cannot be negative.");
        }

        return baseCost + additionalCharge;
    }
}
