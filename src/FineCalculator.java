import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FineCalculator {
    public static final double FINE_PER_DAY = 5.0; // currency units per day late

    /**
     * Calculates the fine based on due date and actual return date.
     * If returned on/before due date, fine is 0.
     */
    public static double calculateFine(LocalDate dueDate, LocalDate returnDate) {
        long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
        if (daysLate <= 0) {
            return 0.0;
        }
        return daysLate * FINE_PER_DAY;
    }
}
