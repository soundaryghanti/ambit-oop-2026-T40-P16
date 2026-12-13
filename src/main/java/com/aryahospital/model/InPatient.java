package com.aryahospital.model;

/** A patient admitted to a room category.
 * @author acer
 * @version 1.0
 * @concept Method overriding: supplies the inpatient stay and consultation charges.
 */
public class InPatient extends Patient {
    private final int roomCategory;

    /** Creates an inpatient.
     * @param patientName patient's full name
     * @param days number of hospital days
     * @param testsDone number of diagnostic tests
     * @param roomCategory room category from 1 to 3
     * @throws IllegalArgumentException if the room category is outside 1 through 3
     */
    public InPatient(String patientName, int days, int testsDone, int roomCategory) {
        super(patientName, days, testsDone);
        if (roomCategory < 1 || roomCategory > 3)
            throw new IllegalArgumentException("Room category must be between 1 and 3");
        this.roomCategory = roomCategory;
    }

    /** Returns the selected room category.
     * @return the room category
     */
    public int getRoomCategory() { return roomCategory; }

    /** Calculates the inpatient stay charge.
     * @param days number of stay days
     * @return charge in rupees
     */
    @Override public double calculateStayCharge(int days) {
        return days * (1500.0 + 1000.0 * (roomCategory - 1));
    }
    /** @return inpatient consultation fee */
    @Override public double getConsultationFee() { return 800.0; }
    /** @return the bill label */
    @Override public String getPatientType() { return "In-patient"; }
}
