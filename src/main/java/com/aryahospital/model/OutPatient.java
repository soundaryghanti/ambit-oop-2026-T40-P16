package com.aryahospital.model;

/** A day-care outpatient.
 * @author acer
 * @version 1.0
 * @concept Method overriding: supplies outpatient-specific charge rules.
 */
public class OutPatient extends Patient {
    /** Creates an outpatient.
     * @param patientName patient's full name
     * @param days number of day-care days
     * @param testsDone number of diagnostic tests
     */
    public OutPatient(String patientName, int days, int testsDone) {
        super(patientName, days, testsDone);
    }
    /** Calculates the outpatient stay charge.
     * @param days number of day-care days
     * @return charge in rupees
     */
    @Override public double calculateStayCharge(int days) { return days * 300.0; }
    /** @return outpatient consultation fee */
    @Override public double getConsultationFee() { return 500.0; }
    /** @return the bill label */
    @Override public String getPatientType() { return "Out-patient"; }
}
