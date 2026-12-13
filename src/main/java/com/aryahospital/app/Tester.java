package com.aryahospital.app;

import com.aryahospital.exception.InvalidTreatmentException;
import com.aryahospital.model.EmergencyPatient;
import com.aryahospital.model.InPatient;
import com.aryahospital.model.OutPatient;
import com.aryahospital.model.Patient;

/** Demonstrates patient billing, validation, and insurance calculations.
 * @author acer
 * @version 1.0
 */
public class Tester {
    /** Prevents creating an instance of this entry-point class. */
    private Tester() { }

    /** Runs the assignment's sample billing scenario.
     * @param args command-line arguments, unused
     */
    public static void main(String[] args) {
        Patient[] patients = {
            new InPatient("Ramesh Kulkarni", 4, 6, 2),
            new OutPatient("Fatima Sheikh", 0, 3),
            new EmergencyPatient("Ajay Shetty", 2, 25),
            new EmergencyPatient("Lalitha Rao", 3, 8)
        };

        for (Patient patient : patients) {
            try {
                patient.displayBill();
            } catch (InvalidTreatmentException ex) {
                System.out.println("Error: " + ex.getMessage());
            } finally {
                System.out.println("----------");
            }
        }

        try {
            System.out.printf("Amount After Insurance (Patient %d): %.2f%n",
                    patients[0].getPatientId(), patients[0].calculateBill(true));
        } catch (InvalidTreatmentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
