package com.aryahospital.contract;

import com.aryahospital.exception.InvalidTreatmentException;

/** Defines shared hospital billing constants and the bill calculation contract.
 * @author acer
 * @version 1.0
 * @concept Interface: sets a common billing contract for every patient.
 */
public interface HospitalCharges {
    /** Charge for each diagnostic test, in rupees. */
    double TEST_CHARGE = 450.0;
    /** One-time patient registration fee, in rupees. */
    double REGISTRATION_FEE = 100.0;
    /** Maximum permitted hospital stay in days. */
    int MAX_DAYS = 60;
    /** Maximum permitted number of diagnostic tests. */
    int MAX_TESTS = 20;
    /** Fraction of the bill covered by insurance. */
    double INSURANCE_COVER = 0.7;

    /** Calculates the complete patient bill.
     * @return total bill in rupees
     * @throws InvalidTreatmentException when stay or test counts are outside the allowed limits
     */
    double calculateBill() throws InvalidTreatmentException;
}
