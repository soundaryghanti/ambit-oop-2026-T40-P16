# Problem 16 : Hospital Billing

**OOP concepts tested:** Packages · Interface · Abstract class · Inheritance · Method overriding · Method overloading · Runtime polymorphism · Checked custom exception · Unchecked exception · Static counter · Encapsulation · Javadoc

---

## Problem Description

**ARYA HOSPITAL** wants to automate patient bills. For each patient the system records the number of **days**
spent in the hospital and the number of **diagnostic tests** done. Every test costs the same, whatever the patient type.

There are three types of patients: **In-patient**, **Out-patient** (day care) and **Emergency**. Each type has its own
stay charge and consultation fee (Table 1). The stay charge of an in-patient depends on the room category.

### Table 1 – Charges by patient type

| Patient Type | Stay Charge | Consultation Fee (₹) |
|---|---|---|
| In-patient | (1500.00 + 1000.00 × (roomCategory − 1)) per day | 800.00 |
| Out-patient | ₹ 300.00 per day-care day | 500.00 |
| Emergency | ₹ 5000.00 for the first day, then ₹ 2500.00 per day | 1500.00 |

> Example: an emergency patient staying 3 days pays 5000.00 + (2 × 2500.00) = ₹ 10000.00 stay charge. 0 days costs 0.

### Table 2 – Common components

| Component | Value |
|---|---|
| TEST_CHARGE | ₹ 450.00 per test |
| REGISTRATION_FEE | ₹ 100.00 |
| MAX_DAYS | 60 days |
| MAX_TESTS | 20 tests |
| INSURANCE_COVER | 70% |

---

## Packages

Organise your code into these four packages. Each folder under `src/main/java` must match its package name.

```
src/main/java/
└── com/aryahospital/
    ├── contract/     HospitalCharges.java   (interface)
    ├── model/        Patient.java   (abstract class)
    │                 InPatient.java
    │                 OutPatient.java
    │                 EmergencyPatient.java
    ├── exception/    InvalidTreatmentException.java
    └── app/          Tester.java   (main method)
```

| Package | Purpose |
|---|---|
| `com.aryahospital.contract` | Interfaces |
| `com.aryahospital.model` | The patient class hierarchy |
| `com.aryahospital.exception` | Custom exceptions |
| `com.aryahospital.app` | The `Tester` program |

- The first line of every file is its `package` statement, e.g. `package com.aryahospital.model;`
- Use `import` to use a class from another package, e.g. `import com.aryahospital.contract.HospitalCharges;`
- Each package folder also contains a `package-info.java` file (see **Documentation**).

---

## Class Diagram

```
                 <<interface>>
   com.aryahospital.contract.HospitalCharges
 --------------------------------------------------
 TEST_CHARGE      : double = 450.0
 REGISTRATION_FEE : double = 100.0
 MAX_DAYS         : int    = 60
 MAX_TESTS        : int    = 20
 INSURANCE_COVER  : double = 0.7
 --------------------------------------------------
 calculateBill() : double  throws InvalidTreatmentException
                       ▲
                       ┆ implements
                       ┆
       <<abstract>> com.aryahospital.model.Patient
 --------------------------------------------------
 - patientId   : int
 - patientName : String
 - days        : int
 - testsDone   : int
 - counter     : int   → static
 --------------------------------------------------
 + Patient(String, int, int)
 + getPatientId()            : int
 + getPatientName()          : String
 + getDays()                 : int
 + getTestsDone()            : int
 + validateTreatment()       : void    throws InvalidTreatmentException
 + calculateBill()           : double  throws InvalidTreatmentException
 + calculateBill(boolean)    : double  throws InvalidTreatmentException
 + displayBill()             : void    throws InvalidTreatmentException
 + calculateStayCharge(int)  : double   → abstract
 + getConsultationFee()      : double   → abstract
 + getPatientType()          : String   → abstract
                       ▲
                       │ extends   (all sub-classes are in com.aryahospital.model)

 InPatient
 --------------------------------------------------
 - roomCategory : int
 --------------------------------------------------
 + InPatient(String, int, int, int)
 + getRoomCategory() : int
 + calculateStayCharge(int) : double
 + getConsultationFee() : double
 + getPatientType() : String

 OutPatient
 --------------------------------------------------
 + OutPatient(String, int, int)
 + calculateStayCharge(int) : double
 + getConsultationFee() : double
 + getPatientType() : String

 EmergencyPatient
 --------------------------------------------------
 + EmergencyPatient(String, int, int)
 + calculateStayCharge(int) : double
 + getConsultationFee() : double
 + getPatientType() : String


   com.aryahospital.exception.InvalidTreatmentException  extends  Exception
 --------------------------------------------------
 + InvalidTreatmentException(String message)


   com.aryahospital.app.Tester
 --------------------------------------------------
 + main(String[]) : void   → static
```

Constructor parameter order:
- `InPatient(patientName, days, testsDone, roomCategory)`
- `OutPatient(patientName, days, testsDone)`
- `EmergencyPatient(patientName, days, testsDone)`

> Use the package, class, field and method names **exactly** as shown above. The automatic grader checks them.

---

## Implementation

**1. `HospitalCharges` interface** – declare the constants of the common-components table and the method `calculateBill()`.

**2. `InvalidTreatmentException` class** – a **checked** exception (extends `Exception`) with a constructor that accepts the error message and passes it to the parent class.

**3. `Patient` abstract class** (implements `HospitalCharges`)

- a) **Auto-generate `patientId` starting from 16001.** Use the static variable `counter`. The counter is shared by all sub-classes, so the first object created (of any type) gets 16001, the next gets 16002, and so on.
- b) `validateTreatment()` checks the values **in this order** and throws `InvalidTreatmentException` with the **exact** message shown:

  | Condition | Exception message |
  |---|---|
  | `days` is negative | `Days cannot be negative` |
  | `days` > `MAX_DAYS` | `Stay cannot exceed 60 days` |
  | `testsDone` is less than 0 or more than `MAX_TESTS` | `Tests must be between 0 and 20` |

  If none of these conditions is true, the method returns normally.

- c) `calculateBill()`
  - Invoke `validateTreatment()`
  - `totalBill = calculateStayCharge(days) + getConsultationFee() + testsDone × TEST_CHARGE + REGISTRATION_FEE`
  - Return `totalBill`

- d) `calculateBill(boolean insured)` – **overloaded** method
  - If `insured` is `true`, return `calculateBill()` reduced by `INSURANCE_COVER` (70%).
  - If `false`, return the same value as `calculateBill()`.

- e) `displayBill()`
  - Calculate the amount first. If the values are invalid, the `InvalidTreatmentException` must propagate to the caller and **nothing** should be printed.
  - Otherwise print the details in exactly this format (amount with 2 decimal places):

  ```
  Patient Id: 16001
  Patient Name: Ramesh Kulkarni
  Patient Type: In-patient
  Days: 4
  Tests Done: 6
  Total Bill: 13600.00
  ```

**4. Sub-classes** – each must **override** the abstract methods.

| Class | `calculateStayCharge(days)` | `getConsultationFee()` | `getPatientType()` |
|---|---|---|---|
| `InPatient` | days × (1500.00 + 1000.00 × (roomCategory − 1)) | 800.0 | `"In-patient"` |
| `OutPatient` | days × 300.00 | 500.0 | `"Out-patient"` |
| `EmergencyPatient` | days × 5000.00 for 0 or 1 day; 5000.00 + (days − 1) × 2500.00 after that | 1500.0 | `"Emergency"` |

- `InPatient` constructor: `roomCategory` (room category) must be between **1 and 3** (both inclusive). Otherwise throw an **`IllegalArgumentException`** (unchecked) with the message `Room category must be between 1 and 3`.
- Each constructor must call the parent constructor using `super(...)`.
- Do **not** write `calculateBill()` in the sub-classes. They inherit it from `Patient`, which calls the overridden methods at runtime.

**5. `Tester` class** (in `com.aryahospital.app`, with the `main` method)

- a) Create an array of type **`Patient`** holding these objects, in this order:

  | # | Type | Patient Name | Days | Tests | Room Category |
  |---|---|---|---|---|---|
  | 1 | In-patient | Ramesh Kulkarni | 4 | 6 | 2 |
  | 2 | Out-patient | Fatima Sheikh | 0 | 3 | – |
  | 3 | Emergency | Ajay Shetty | 2 | 25 | – |
  | 4 | Emergency | Lalitha Rao | 3 | 8 | – |

- b) Loop over the array. For each object, call `displayBill()` inside a `try` block.
  - `catch` the `InvalidTreatmentException` and print `Error: ` followed by the exception message.
  - In the `finally` block print a line of ten hyphens: `----------`
- c) After the loop, print the result of `calculateBill(true)` for the **first** object, in this format:
  `Amount After Insurance (Patient 16001): 4080.00`

### Expected console output

```
Patient Id: 16001
Patient Name: Ramesh Kulkarni
Patient Type: In-patient
Days: 4
Tests Done: 6
Total Bill: 13600.00
----------
Patient Id: 16002
Patient Name: Fatima Sheikh
Patient Type: Out-patient
Days: 0
Tests Done: 3
Total Bill: 1950.00
----------
Error: Tests must be between 0 and 20
----------
Patient Id: 16004
Patient Name: Lalitha Rao
Patient Type: Emergency
Days: 3
Tests Done: 8
Total Bill: 15200.00
----------
Amount After Insurance (Patient 16001): 4080.00
```

---

## Documentation (your project report)

Your Javadoc comments **are** your project report. The command `make-report` turns them into a website (`report/html/index.html`) and a PDF (`report/Project-Report.pdf`). Write them as you code, not at the end.

**1. Report front page: `overview.html`.** Fill in all eight sections in your own words, at least 25 words each. Keep the `<h2>` headings exactly as given.

**2. Every package:** a `package-info.java` with a comment explaining what the package contains:

```java
/**
 * The patient class hierarchy. Patient is the abstract base class and the
 * sub-classes supply the charges that differ for each type.
 */
package com.aryahospital.model;
```

**3. Every class and interface:** a description, `@author` (the member who wrote it) and `@version`.

**4. Every public constructor, method and constant:** a description, plus
- `@param` for every parameter
- `@return` for every non-void method
- `@throws` for every exception the method declares, saying **when** it is thrown

**5. `@concept` tags.** Mark where you applied each OOP concept. The text before the colon must be one of the names below, written exactly as shown. **Each of these seven must appear at least once:**

`Interface` · `Abstract class` · `Inheritance` · `Method overriding` · `Method overloading` · `Runtime polymorphism` · `Custom checked exception`

You may add others (for example `Encapsulation` or `Unchecked exception`).

> **Tip:** Javadoc comments are HTML. Inside a comment write `&amp;` for &, `&lt;` for < and `&gt;` for >, otherwise the report will not build.

**6. Optional `@contributor` tag.** Use `@contributor Name (USN)` on any method to show who wrote it. It appears under **Written by** in the report.

Example:

```java
/**
 * days × (1500.00 + 1000.00 × (roomCategory − 1)).
 *
 * @param days number of days
 * @return the stay charge in rupees
 * @concept Method overriding: replaces the abstract method with the in-patient rule.
 * @contributor Ravi Patil (2AB24AI041)
 */
@Override
public double calculateStayCharge(int days) { ... }
```

---

## Commands

You need **Java 17 or newer** and **Maven**. Run these from the project folder.

| Task | Windows | Linux / macOS |
|---|---|---|
| Run all checks and see your score | `run-tests.bat` | `./run-tests.sh` |
| Run the program | `run-tests.bat run` | `./run-tests.sh run` |
| Build your report (HTML + PDF) | `make-report.bat` | `./make-report.sh` |

The PDF is created with Google Chrome or Microsoft Edge, so one of them must be installed.

---

## How you will be graded

Every time you push, the autograder grades your latest commit within a few minutes. You will see:
- a **✓ or ✗ next to your commit** on GitHub, showing your score (e.g. `Autograder: 96/120`)
- the **Autograder Report** issue in your repository, listing every check that failed and why

Marks within each check are proportional: passing 8 of 10 cases in a 22-mark check gives 17.6 marks.

| Check | What it tests | Marks |
|---|---|---|
| Structure | Packages, interface, abstract class, inheritance, field access, overriding, exception type | 22 |
| Constants | Values in `HospitalCharges` | 6 |
| Constructors & Getters | Constructors set fields; getters return them | 10 |
| ID Generation | IDs start at 16001 and are shared across all sub-classes | 6 |
| Validation & Exceptions | Every validation rule and boundary, exact messages, checked vs unchecked | 22 |
| Calculation | Every charge rule and boundary, the total, the overloaded method | 22 |
| Polymorphism | Correct overridden method runs through a `Patient` reference | 10 |
| Output | `displayBill()` format and the complete `Tester` output | 10 |
| Documentation | Javadoc builds; every class, member, parameter, return and exception documented; `package-info.java`; `@concept` tags; report sections | 12 |
| **Total** | | **120** |

> The autograder always uses the **official** tests. Changing the files in `src/test` on your side will not change your marks.
