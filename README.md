# Hospital Management System

[![CI](https://github.com/youssefmoharm/Hospital-system/actions/workflows/ci.yml/badge.svg)](https://github.com/youssefmoharm/Hospital-system/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-17%2B-orange)

A Java application for running the front desk of a small hospital: registering patients, scheduling appointments, keeping a priority waiting list, billing, and generating reports. It has a console version and a Swing GUI, and is built on hand-written data structures (a binary search tree and a linked priority queue).

![Swing GUI showing the priority waiting list](docs/gui-waiting-list.png)

*The Swing GUI with three sample patients. The waiting list puts the priority-8 patient first.*

The full write-up is in [`Hospital_Management_System_Report.pdf`](Hospital_Management_System_Report.pdf).

## Features

- **Patients:** register a patient with name, age, contact details, priority and medical history; search by ID; update contact information.
- **Appointments:** schedule, reschedule and cancel appointments. Dates are validated (`YYYY-MM-DD`) and times are normalised (`9:30 AM`).
- **Waiting list:** patients are queued by priority (0 to 10), first come first served within the same priority.
- **Billing:** set a bill, take payments (never more than the balance) and see the outstanding amount.
- **Reports:** a patient report (history and visits), an appointment report sorted by date, and a revenue report.
- **Two interfaces:** a console menu (`Main`) and a Swing window (`HospitalManagementGUI`).

## Getting started

Requires Java 17 or newer.

```bash
git clone https://github.com/youssefmoharm/Hospital-system.git
cd Hospital-system
javac -d out *.java
java -cp out Main                    # console version
java -cp out HospitalManagementGUI   # Swing GUI
```

## Running the tests

```bash
javac -d out *.java test/*.java
java -ea -cp out HospitalSystemTest
```

`test/HospitalSystemTest.java` has 30 dependency-free checks. They cover the BST, the priority queue, appointments, report sorting, billing, revenue and input validation. GitHub Actions runs them on Java 17 and 21, plus a scripted console session.

## How a visit flows

1. **Register** the patient. They get an ID and join the waiting list at their priority.
2. **Schedule** an appointment for that ID. The date and time are checked before saving.
3. **Bill** the patient, then **take payments** until the balance is zero.
4. **Report** on a patient, on all appointments in date order, or on total revenue.

A short console session:

```text
--- Hospital Management System ---
Choose an option: 1
Enter patient name: Omar Hassan
Enter patient age: 61
Enter patient email: omar@example.com
Enter priority (higher number means higher priority): 8
Patient added successfully. Your ID is 1
Omar Hassan has been added to the waiting list with priority 8.
Choose an option: 2
Enter patient ID to schedule appointment: 1
Enter appointment date (YYYY-MM-DD): 2026-12-20
Enter appointment time (HH:MM AM/PM): 9:30 AM
Appointment scheduled for Omar Hassan on 2026-12-20 at 9:30 AM
```

## Data structures

| Structure | Class | Used for | Cost |
|---|---|---|---|
| Binary search tree | `PatientBST` (`PatientBST.java`) | Patients keyed by ID, in-order listing | O(log n) average lookup |
| Linked priority queue | `Queue`, `WaitingList` | Waiting list ordered by priority | O(n) insert, O(1) peek |
| Bubble sort | `ReportGenerator` | Appointment report by date | O(n²) |

## Project structure

| File | Purpose |
|---|---|
| `Main.java` | Console menu |
| `HospitalManagementGUI.java` | Swing interface |
| `PatientManagementSystem.java` | Ties patients, appointments and billing together |
| `Patient.java` | Patient model |
| `PatientBST.java` | Binary search tree of patients keyed by ID |
| `Appointment.java`, `Billing.java` | Appointment and billing models |
| `Queue.java`, `WaitingList.java` | Priority waiting list |
| `ReportGenerator.java` | Patient, appointment and revenue reports |
| `ConsoleInput.java` | Validated console input |
| `test/HospitalSystemTest.java` | Unit checks |

## Input rules

| Field | Rule |
|---|---|
| Age | 0 to 130 |
| Priority | 0 to 10 (higher is more urgent) |
| Date | A real date in `YYYY-MM-DD` |
| Time | `HH:MM AM/PM` |
| Amounts | Non-negative numbers |

## Limitations

- Data is held in memory only.
- Patient IDs are assigned in sequence and patients can't be deleted.

## Author

Youssef Moharm, [GitHub](https://github.com/youssefmoharm)

## Licence

[MIT](LICENSE)
