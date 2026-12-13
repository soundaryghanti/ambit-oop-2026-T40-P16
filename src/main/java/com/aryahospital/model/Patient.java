package com.aryahospital.model;

import com.aryahospital.contract.HospitalCharges;
import com.aryahospital.exception.InvalidTreatmentException;

/** Represents a hospital patient and shared billing behavior.
 * @author acer
 * @version 1.0
 * @concept Abstract class: defines common patient data and abstract type-specific charges.
 * @concept Inheritance: patient categories inherit the common identity and billing behavior.
 * @concept Method overloading: provides insured and ordinary bill calculations.
 * @concept Custom checked exception: invalid stay or test counts are reported to callers.
 */
public abstract class Patient implements HospitalCharges {
    private static int counter = 16001;
    private final int patientId;
    private final String patientName;
    private final int days;
    private final int testsDone;

    /** Creates a patient and assigns the next shared patient ID.
     * @param patientName patient's full name
     * @param days number of hospital days
     * @param testsDone number of diagnostic tests
     */
    public Patient(String patientName, int days, int testsDone) {
        this.patientId = counter++;
        this.patientName = patientName;
        this.days = days;
        this.testsDone = testsDone;
    }

    /** Returns the generated patient ID assigned when the object was created.
     * @return the generated patient ID
     */
    public int getPatientId() { return patientId; }
    /** Returns the patient's full name.
     * @return the patient's name
     */
    public String getPatientName() { return patientName; }
    /** Returns the recorded length of stay.
     * @return the number of hospital days
     */
    public int getDays() { return days; }
    /** Returns the number of diagnostic tests recorded for the patient.
     * @return the number of diagnostic tests
     */
    public int getTestsDone() { return testsDone; }

    /** Validates stay and test counts in the specified order.
     * @throws InvalidTreatmentException if days or test count is outside the allowed range
     */
    public void validateTreatment() throws InvalidTreatmentException {
        if (days < 0) throw new InvalidTreatmentException("Days cannot be negative");
        if (days > MAX_DAYS) throw new InvalidTreatmentException("Stay cannot exceed 60 days");
        if (testsDone < 0 || testsDone > MAX_TESTS)
            throw new InvalidTreatmentException("Tests must be between 0 and 20");
    }

    /** Computes the total charge using the runtime patient-type rules.
     * @return total bill in rupees
     * @throws InvalidTreatmentException if stay or test counts are invalid
     * @concept Runtime polymorphism: overridden stay and consultation rules are selected for the actual patient type.
     */
    @Override
    public double calculateBill() throws InvalidTreatmentException {
        validateTreatment();
        return calculateStayCharge(days) + getConsultationFee() + testsDone * TEST_CHARGE + REGISTRATION_FEE;
    }

    /** Computes a bill with an optional insurance reduction.
     * @param insured whether to apply the insurance cover
     * @return bill after any insurance reduction
     * @throws InvalidTreatmentException if stay or test counts are invalid
     */
    public double calculateBill(boolean insured) throws InvalidTreatmentException {
        double amount = calculateBill();
        return insured ? amount * (1.0 - INSURANCE_COVER) : amount;
    }

    /** Prints the patient's bill after successful validation.
     * @throws InvalidTreatmentException if stay or test counts are invalid; nothing is printed
     */
    public void displayBill() throws InvalidTreatmentException {
        double total = calculateBill();
        System.out.println("Patient Id: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient Type: " + getPatientType());
        System.out.println("Days: " + days);
        System.out.println("Tests Done: " + testsDone);
        System.out.printf("Total Bill: %.2f%n", total);
    }

    /** Calculates the stay charge for a specific number of days.
     * @param days number of stay days
     * @return stay charge in rupees
     */
    public abstract double calculateStayCharge(int days);
    /** Returns the consultation fee for this patient's category.
     * @return consultation fee in rupees
     */
    public abstract double getConsultationFee();
    /** Returns the patient type label used on the bill.
     * @return patient type label used on the bill
     */
    public abstract String getPatientType();
}
