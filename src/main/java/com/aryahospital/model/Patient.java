package com.aryahospital.model;

import com.aryahospital.contract.HospitalCharges;
import com.aryahospital.exception.InvalidTreatmentException;

public abstract class Patient implements HospitalCharges {
    private final int patientId;
    private final String name;
    private final String treatment;
    private final double treatmentCost;

    public Patient(int patientId, String name, String treatment, double treatmentCost)
            throws InvalidTreatmentException {

        if (patientId <= 0) {
            throw new IllegalArgumentException("Patient ID must be positive.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient name cannot be empty.");
        }
        if (treatment == null || treatment.trim().isEmpty()) {
            throw new InvalidTreatmentException("Treatment cannot be empty.");
        }
        if (treatmentCost < 0) {
            throw new InvalidTreatmentException("Treatment cost cannot be negative.");
        }

        this.patientId = patientId;
        this.name = name;
        this.treatment = treatment;
        this.treatmentCost = treatmentCost;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public String getTreatment() {
        return treatment;
    }

    protected double getTreatmentCost() {
        return treatmentCost;
    }

    public abstract String getPatientType();

    @Override
    public abstract double calculateBill();
}
