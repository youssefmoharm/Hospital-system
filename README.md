# Hospital-system
The Hospital Management System is software that streamlines hospital operations, including patient management, appointment scheduling, billing, and reporting. It uses efficient data structures like BSTs and queues, features a user-friendly GUI, and enhances productivity by reducing errors and enabling data-driven decision-making.

[![CI](https://github.com/youssefmoharm/Hospital-system/actions/workflows/ci.yml/badge.svg)](https://github.com/youssefmoharm/Hospital-system/actions/workflows/ci.yml)

## Run it

Requires Java 17 or newer.

```bash
javac -d out *.java
java -cp out Main                    # console version
java -cp out HospitalManagementGUI   # Swing GUI
```

## Test it

```bash
javac -d out *.java test/*.java
java -ea -cp out HospitalSystemTest
```

The 30 checks cover the patient binary search tree, the priority waiting list, appointment scheduling, cancellation and sorting, billing, and input validation. CI runs them on Java 17 and 21, plus a scripted console session.

## Data structures

| Structure | Used for |
|---|---|
| Binary search tree (`PatientBST`) | Patients keyed by ID: O(log n) average lookup, in-order listing |
| Linked priority queue (`Queue`) | Waiting list ordered by priority, first come first served within a priority |
| Bubble sort (`ReportGenerator`) | Appointment report ordered by date |

## Input rules

Age is 0 to 130, priority is 0 to 10, dates use `YYYY-MM-DD` and must exist, and times use `HH:MM AM/PM`. Invalid input re-prompts instead of crashing. Data is held in memory only.
