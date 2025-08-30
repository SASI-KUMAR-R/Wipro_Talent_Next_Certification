import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class dataAndTimeDemo {
	public static void main(String[] args) 
	{
		// Date
		LocalDate todayDate = LocalDate.now();
		System.out.println(todayDate);
		System.out.println(todayDate.minusDays(1));
		System.out.println(todayDate.minusDays(10));
		System.out.println(todayDate.minusWeeks(123));
		System.out.println(todayDate.isLeapYear());
		
		// Time
		LocalTime nowTime = LocalTime.now() ;
		System.out.println(nowTime);
		
		// Date And Time
		LocalDateTime today = LocalDateTime.now();
		System.out.println(today);
		
		// Formatting the data
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-mm-yyy HH:mm:ss");
		String formatString = today.format(format);
		System.out.println(formatString);
		
		//clock
		Clock c = Clock.systemDefaultZone();
		System.out.println(c);
		
 	}
}
