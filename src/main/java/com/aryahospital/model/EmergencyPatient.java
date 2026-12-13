package com.aryahospital.model;

/** A patient receiving emergency care.
 * @author acer
 * @version 1.0
 * @concept Method overriding: supplies emergency-specific charge rules.
 */
public class EmergencyPatient extends Patient {
    /** Creates an emergency patient.
     * @param patientName patient's full name
     * @param days number of hospital days
     * @param testsDone number of diagnostic tests
     */
    public EmergencyPatient(String patientName, int days, int testsDone) {
        super(patientName, days, testsDone);
    }
    /** Calculates emergency stay charge, including the first-day rate.
     * @param days number of stay days
     * @return charge in rupees
     */
    @Override public double calculateStayCharge(int days) {
        if (days == 0) return 0.0;
        return 5000.0 + (days - 1) * 2500.0;
    }
    /** @return emergency consultation fee */
    @Override public double getConsultationFee() { return 1500.0; }
    /** @return the bill label */
    @Override public String getPatientType() { return "Emergency"; }
}
