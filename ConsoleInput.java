import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.Scanner;

/** Line-based console input that re-prompts on bad values instead of crashing. */
public class ConsoleInput {
    private static final DateTimeFormatter TIME_12H = DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH);

    private final Scanner scanner;

    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public String line(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            System.out.println("\nInput closed. Exiting.");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    public String nonEmpty(String prompt) {
        while (true) {
            String value = line(prompt);
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    public int integer(String prompt, int min, int max) {
        while (true) {
            String value = line(prompt);
            try {
                int n = Integer.parseInt(value);
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException ignored) {
                // handled below
            }
            System.out.println("Please enter a whole number from " + min + " to " + max + ".");
        }
    }

    public double amount(String prompt) {
        while (true) {
            String value = line(prompt).replace("$", "");
            try {
                double d = Double.parseDouble(value);
                if (Double.isFinite(d) && d >= 0) {
                    return d;
                }
            } catch (NumberFormatException ignored) {
                // handled below
            }
            System.out.println("Please enter a non-negative amount, for example 150 or 99.50.");
        }
    }

    /** Returns the date as YYYY-MM-DD. */
    public String date(String prompt) {
        while (true) {
            String value = line(prompt);
            if (isValidDate(value)) {
                return value;
            }
            System.out.println("Please use the format YYYY-MM-DD, for example 2025-03-14.");
        }
    }

    /** Returns the time normalised to h:mm AM/PM. */
    public String time(String prompt) {
        while (true) {
            String normalised = normaliseTime(line(prompt));
            if (normalised != null) {
                return normalised;
            }
            System.out.println("Please use the format HH:MM AM/PM, for example 9:30 AM.");
        }
    }

    public static boolean isValidDate(String value) {
        try {
            LocalDate.parse(value);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static String normaliseTime(String value) {
        try {
            String cleaned = value.trim().toUpperCase(Locale.ENGLISH).replaceAll("\\s+", " ");
            if (cleaned.matches("\\d{1,2}:\\d{2}(AM|PM)")) {
                cleaned = cleaned.substring(0, cleaned.length() - 2) + " " + cleaned.substring(cleaned.length() - 2);
            }
            return LocalTime.parse(cleaned, TIME_12H).format(TIME_12H);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}
