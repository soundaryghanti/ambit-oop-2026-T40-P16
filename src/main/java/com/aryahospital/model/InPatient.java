package com.aryahospital.model;

import com.aryahospital.exception.InvalidTreatmentException;

public class InPatient extends Patient {
    private final int daysAdmitted;
    private final double roomChargePerDay;

    public InPatient(int patientId, String name, String treatment, double treatmentCost,
                     int daysAdmitted, double roomChargePerDay)
            throws InvalidTreatmentException {
        super(patientId, name, treatment, treatmentCost);

        if (daysAdmitted <= 0) {
            throw new IllegalArgumentException("Days admitted must be at least 1.");
        }
        if (roomChargePerDay < 0) {
            throw new IllegalArgumentException("Room charge cannot be negative.");
        }

        this.daysAdmitted = daysAdmitted;
        this.roomChargePerDay = roomChargePerDay;
    }

    @Override
    public String getPatientType() {
        return "Inpatient";
    }

    @Override
    public double calculateBill() {
        return getTreatmentCost() + (daysAdmitted * roomChargePerDay);
    }
}
