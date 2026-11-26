import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class DateFormats {
    public static void main(String[] args) {
        LocalDate today=LocalDate.now();
        System.out.println(today.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        System.out.println(today.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println(today.format(DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy")));
    }
}
