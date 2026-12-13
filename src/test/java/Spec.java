import java.util.LinkedHashMap;
import java.util.Map;

/** Problem data used by the official tests (generated - do not edit). */
final class Spec {

    static final Map<String, String> PACKAGE_OF = new LinkedHashMap<>();
    static {
        PACKAGE_OF.put("HospitalCharges", "com.aryahospital.contract");
        PACKAGE_OF.put("Patient", "com.aryahospital.model");
        PACKAGE_OF.put("InPatient", "com.aryahospital.model");
        PACKAGE_OF.put("OutPatient", "com.aryahospital.model");
        PACKAGE_OF.put("EmergencyPatient", "com.aryahospital.model");
        PACKAGE_OF.put("InvalidTreatmentException", "com.aryahospital.exception");
        PACKAGE_OF.put("Tester", "com.aryahospital.app");
    }
    static final String[] PACKAGES = {"com.aryahospital.contract", "com.aryahospital.model", "com.aryahospital.exception", "com.aryahospital.app"};
    static final String[] CONCEPTS = {"Interface", "Abstract class", "Inheritance", "Method overriding", "Method overloading", "Runtime polymorphism", "Custom checked exception"};
    static final String IFACE = "HospitalCharges", EXC = "InvalidTreatmentException", BASE = "Patient";
    static final String CALC = "calculateBill", VALIDATE = "validateTreatment", TYPE_METHOD = "getPatientType", DISPLAY_METHOD = "displayBill";
    static final Class<?> OVERLOAD_PARAM = boolean.class;
    static final Object OVERLOAD_SAMPLE_ARG = true;
    static final String ID_FIELD = "patientId";
    static final int ID_START = 16001;
    static final Object[][] CONSTANTS = {{"TEST_CHARGE", double.class, 450.0}, {"REGISTRATION_FEE", double.class, 100.0}, {"MAX_DAYS", int.class, 60}, {"MAX_TESTS", int.class, 20}, {"INSURANCE_COVER", double.class, 0.7}};
    static final Object[][] BASE_FIELDS = {{"patientName", String.class}, {"days", int.class}, {"testsDone", int.class}};
    static final Object[][] ABSTRACT = {{"calculateStayCharge", double.class, new Class<?>[]{int.class}}, {"getConsultationFee", double.class, new Class<?>[]{}}};
    static final String[] SUBS = {"InPatient", "OutPatient", "EmergencyPatient"};
    static final String[] SUB_TYPES = {"In-patient", "Out-patient", "Emergency"};
    static final Class<?>[][] SUB_CTOR = {{String.class, int.class, int.class, int.class}, {String.class, int.class, int.class}, {String.class, int.class, int.class}};
    static final String[] EXTRA_FIELD = {"roomCategory", null, null};
    static final int EXTRA_SUB = 0;
    static final String EXTRA_MESSAGE = "Room category must be between 1 and 3";
    static final int[] EXTRA_BAD = {0, 4, -1};
    static final int[] EXTRA_GOOD = {1, 2, 3};
    static final Object[][] SAMPLE = {{"Ramesh Kulkarni", 4, 6, 2}, {"Fatima Sheikh", 0, 3}, {"Lalitha Rao", 3, 8}};
    static final Object[][] GETTERS = {
        {0, new Object[]{"Ramesh Kulkarni", 4, 6, 2}, "getPatientName", "Ramesh Kulkarni"},
        {0, new Object[]{"Ramesh Kulkarni", 4, 6, 2}, "getDays", 4},
        {0, new Object[]{"Ramesh Kulkarni", 4, 6, 2}, "getTestsDone", 6},
        {0, new Object[]{"Ramesh Kulkarni", 4, 6, 2}, "getRoomCategory", 2},
        {1, new Object[]{"Fatima Sheikh", 0, 3}, "getPatientName", "Fatima Sheikh"},
        {1, new Object[]{"Fatima Sheikh", 0, 3}, "getDays", 0},
        {1, new Object[]{"Fatima Sheikh", 0, 3}, "getTestsDone", 3},
        {2, new Object[]{"Lalitha Rao", 3, 8}, "getPatientName", "Lalitha Rao"},
        {2, new Object[]{"Lalitha Rao", 3, 8}, "getDays", 3},
        {2, new Object[]{"Lalitha Rao", 3, 8}, "getTestsDone", 8}};
    static final Object[][] VALID = {
        {0, new Object[]{"Ramesh Kulkarni", 4, 6, 2}},
        {1, new Object[]{"Fatima Sheikh", 0, 3}},
        {2, new Object[]{"Lalitha Rao", 3, 8}},
        {1, new Object[]{"B", 0, 0}},
        {1, new Object[]{"B", 60, 20}},
        {0, new Object[]{"A", 0, 0, 1}},
        {0, new Object[]{"A", 60, 20, 3}},
        {2, new Object[]{"C", 1, 0}}};
    static final Object[][] INVALID = {
        {0, new Object[]{"A", -1, 2, 1}, "Days cannot be negative"},
        {1, new Object[]{"B", 61, 0}, "Stay cannot exceed 60 days"},
        {2, new Object[]{"C", 3, -1}, "Tests must be between 0 and 20"},
        {1, new Object[]{"B", 0, 21}, "Tests must be between 0 and 20"},
        {2, new Object[]{"C", -2, 30}, "Days cannot be negative"}};
    static final Object[][] ABSTRACT_CASES = {
        {0, new Object[]{"Ramesh Kulkarni", 4, 6, 2}, "calculateStayCharge", new Class<?>[]{int.class}, new Object[]{0}, 0.0},
        {0, new Object[]{"Ramesh Kulkarni", 4, 6, 2}, "calculateStayCharge", new Class<?>[]{int.class}, new Object[]{1}, 2500.0},
        {0, new Object[]{"Ramesh Kulkarni", 4, 6, 2}, "calculateStayCharge", new Class<?>[]{int.class}, new Object[]{2}, 5000.0},
        {0, new Object[]{"Ramesh Kulkarni", 4, 6, 2}, "calculateStayCharge", new Class<?>[]{int.class}, new Object[]{10}, 25000.0},
        {0, new Object[]{"Ramesh Kulkarni", 4, 6, 2}, "getConsultationFee", new Class<?>[]{}, new Object[]{}, 800.0},
        {1, new Object[]{"Fatima Sheikh", 0, 3}, "calculateStayCharge", new Class<?>[]{int.class}, new Object[]{0}, 0.0},
        {1, new Object[]{"Fatima Sheikh", 0, 3}, "calculateStayCharge", new Class<?>[]{int.class}, new Object[]{1}, 300.0},
        {1, new Object[]{"Fatima Sheikh", 0, 3}, "calculateStayCharge", new Class<?>[]{int.class}, new Object[]{2}, 600.0},
        {1, new Object[]{"Fatima Sheikh", 0, 3}, "calculateStayCharge", new Class<?>[]{int.class}, new Object[]{10}, 3000.0},
        {1, new Object[]{"Fatima Sheikh", 0, 3}, "getConsultationFee", new Class<?>[]{}, new Object[]{}, 500.0},
        {2, new Object[]{"Lalitha Rao", 3, 8}, "calculateStayCharge", new Class<?>[]{int.class}, new Object[]{0}, 0.0},
        {2, new Object[]{"Lalitha Rao", 3, 8}, "calculateStayCharge", new Class<?>[]{int.class}, new Object[]{1}, 5000.0},
        {2, new Object[]{"Lalitha Rao", 3, 8}, "calculateStayCharge", new Class<?>[]{int.class}, new Object[]{2}, 7500.0},
        {2, new Object[]{"Lalitha Rao", 3, 8}, "calculateStayCharge", new Class<?>[]{int.class}, new Object[]{10}, 27500.0},
        {2, new Object[]{"Lalitha Rao", 3, 8}, "getConsultationFee", new Class<?>[]{}, new Object[]{}, 1500.0}};
    static final Object[][] TOTALS = {
        {0, new Object[]{"A", 4, 6, 2}, 13600.0},
        {0, new Object[]{"A", 1, 0, 1}, 2400.0},
        {1, new Object[]{"B", 0, 3}, 1950.0},
        {1, new Object[]{"B", 2, 1}, 1650.0},
        {2, new Object[]{"C", 1, 0}, 6600.0},
        {2, new Object[]{"C", 3, 8}, 15200.0}};
    static final Object[][] OVERLOADS = {
        {0, new Object[]{"A", 4, 6, 2}, true, 4080.0},
        {0, new Object[]{"A", 4, 6, 2}, false, 13600.0},
        {2, new Object[]{"C", 3, 8}, true, 4560.0}};
    static final Object[][] POLY = {
        {0, new Object[]{"A", 2, 0, 1}, "In-patient", "calculateStayCharge", new Class<?>[]{int.class}, new Object[]{2}, 3000.0, 3900.0},
        {1, new Object[]{"B", 2, 0}, "Out-patient", "calculateStayCharge", new Class<?>[]{int.class}, new Object[]{2}, 600.0, 1200.0},
        {2, new Object[]{"C", 2, 0}, "Emergency", "calculateStayCharge", new Class<?>[]{int.class}, new Object[]{2}, 7500.0, 9100.0}};
    static final Object[] DISPLAY = {0, new Object[]{"Ramesh Kulkarni", 4, 6, 2}, "Patient Id: 16001\nPatient Name: Ramesh Kulkarni\nPatient Type: In-patient\nDays: 4\nTests Done: 6\nTotal Bill: 13600.00"};
    static final Object[] DISPLAY2 = {2, new Object[]{"Lalitha Rao", 3, 8}, "Total Bill: 15200.00"};
    static final Object[] DISPLAY_INVALID = {2, new Object[]{"Ajay Shetty", 2, 25}, "Tests must be between 0 and 20"};
    static final String TESTER_OUTPUT = "Patient Id: 16001\nPatient Name: Ramesh Kulkarni\nPatient Type: In-patient\nDays: 4\nTests Done: 6\nTotal Bill: 13600.00\n----------\nPatient Id: 16002\nPatient Name: Fatima Sheikh\nPatient Type: Out-patient\nDays: 0\nTests Done: 3\nTotal Bill: 1950.00\n----------\nError: Tests must be between 0 and 20\n----------\nPatient Id: 16004\nPatient Name: Lalitha Rao\nPatient Type: Emergency\nDays: 3\nTests Done: 8\nTotal Bill: 15200.00\n----------\nAmount After Insurance (Patient 16001): 4080.00";
}
