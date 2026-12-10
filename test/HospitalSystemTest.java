import java.util.List;

/**
 * Dependency-free tests. Run with:
 *   javac -d out *.java test/*.java && java -ea -cp out HospitalSystemTest
 */
public class HospitalSystemTest {
    private static int passed = 0;

    private static void check(boolean condition, String name) {
        if (!condition) {
            throw new AssertionError("FAILED: " + name);
        }
        passed++;
    }

    private static Patient patient(int id, String name, int priority) {
        return new Patient(id, name, 40, name.toLowerCase() + "@example.com", priority);
    }

    public static void main(String[] args) {
        // Binary search tree
        PatientManagementSystem pms = new PatientManagementSystem();
        int[] ids = {5, 2, 8, 1, 9, 3};
        for (int id : ids) {
            pms.addPatient(patient(id, "P" + id, 1));
        }
        check(pms.patientBST.getSize() == 6, "BST size counts every patient");
        check(pms.findPatient(8).getName().equals("P8"), "BST finds right subtree");
        check(pms.findPatient(1).getName().equals("P1"), "BST finds left leaf");
        check(pms.findPatient(42) == null, "missing patient returns null");
        pms.addPatient(patient(5, "Duplicate", 1));
        check(pms.patientBST.getSize() == 6, "duplicate IDs are not inserted twice");

        // Priority queue / waiting list
        WaitingList wl = new WaitingList();
        wl.addToWaitList(patient(1, "Low", 1));
        wl.addToWaitList(patient(2, "High", 9));
        wl.addToWaitList(patient(3, "Mid", 5));
        wl.addToWaitList(patient(4, "MidLater", 5));
        check(wl.queue.front.data.getName().equals("High"), "highest priority first");
        check(wl.queue.front.next.data.getName().equals("Mid"), "equal priority keeps arrival order (1)");
        check(wl.queue.front.next.next.data.getName().equals("MidLater"), "equal priority keeps arrival order (2)");
        check(wl.queue.rear.data.getName().equals("Low"), "rear is lowest priority");
        check(wl.removeFromWaitList(3).getName().equals("Mid"), "remove by ID from the middle");
        check(wl.removeFromWaitList(1).getName().equals("Low"), "remove the rear");
        check(wl.queue.rear.data.getName().equals("MidLater"), "rear pointer updated after removing the rear");
        check(wl.removeFromWaitList(99) == null, "removing an unknown ID returns null");

        // Appointments
        pms.scheduleAppointment(2, "2025-03-14", "9:30 AM");
        pms.scheduleAppointment(2, "2025-01-02", "10:00 AM");
        check(pms.appointmentRecords.size() == 2, "appointments recorded");
        Appointment first = pms.findAppointment(1);
        first.reschedule("2025-04-01", "11:00 AM");
        check(pms.cancelAppointment(2), "rescheduled appointment can still be cancelled");
        check(first.getStatus().equals("Cancelled"), "first active appointment cancelled");
        check(pms.cancelAppointment(2), "second appointment cancelled next");
        check(!pms.cancelAppointment(2), "nothing left to cancel");
        String report = pms.generateReport("APPOINTMENT", pms.appointmentRecords);
        check(report.indexOf("2025-01-02") < report.indexOf("2025-04-01"), "appointment report sorted by date");

        // Billing
        Patient p8 = pms.findPatient(8);
        Billing bill = pms.findBillingRecord(p8);
        check(bill == pms.findBillingRecord(p8), "one billing record per patient");
        bill.setManualBillingAmount(200);
        bill.addPayment(50);
        bill.addPayment(500); // exceeds balance, refused
        bill.addPayment(-1);  // invalid, refused
        check(bill.getOutstandingBalance() == 150, "outstanding balance after payment");
        check(bill.getTotalPayments() == 50, "only valid payments recorded");
        String revenue = pms.generateReport("REVENUE", pms.billingRecords);
        check(revenue.contains("Total Revenue: $50.00"), "revenue report totals payments");

        // Input validation helpers
        check(ConsoleInput.isValidDate("2025-02-28"), "valid date");
        check(!ConsoleInput.isValidDate("2025-02-30"), "impossible date rejected");
        check(!ConsoleInput.isValidDate("14/03/2025"), "wrong date format rejected");
        check("9:30 AM".equals(ConsoleInput.normaliseTime("09:30 am")), "time normalised");
        check("2:05 PM".equals(ConsoleInput.normaliseTime("2:05PM")), "time without space accepted");
        check(ConsoleInput.normaliseTime("25:00 PM") == null, "invalid time rejected");

        List<String> history = patient(1, "X", 1).getMedicalHistory();
        history.add("Asthma");
        check(history.size() == 1, "medical history is mutable list");

        System.out.println("All " + passed + " checks passed.");
    }
}
