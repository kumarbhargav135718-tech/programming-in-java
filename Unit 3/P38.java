import java.util.GregorianCalendar;
import java.util.Calendar;
public class GregorianCalendarDemo {
    public static void main(String[] args) {
        GregorianCalendar c=new GregorianCalendar();
        System.out.println("Date: "+c.get(Calendar.DAY_OF_MONTH)+"/"+(c.get(Calendar.MONTH)+1)+"/"+c.get(Calendar.YEAR));
        System.out.println("Leap year? "+c.isLeapYear(c.get(Calendar.YEAR)));
        System.out.println("Week of year: "+c.get(Calendar.WEEK_OF_YEAR));
    }
}
