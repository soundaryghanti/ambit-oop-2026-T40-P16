package com.aryahospital.exception;

/** Reports an invalid patient stay or diagnostic test count.
 * @author acer
 * @version 1.0
 * @concept Custom checked exception: callers must handle invalid treatment input.
 */
public class InvalidTreatmentException extends Exception {
    /** Creates an exception with a descriptive message.
     * @param message explanation of the invalid treatment value
     */
    public InvalidTreatmentException(String message) { super(message); }
}
