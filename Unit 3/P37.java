import java.time.LocalDate;
public class DateAddSubtract {
    public static void main(String[] args) {
        LocalDate today=LocalDate.now();
        System.out.println("Today: "+today);
        System.out.println("After 10 days: "+today.plusDays(10));
        System.out.println("Before 1 month: "+today.minusMonths(1));
    }
}
