import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Time {
	public static void timeApp() {
		LocalDateTime TDnow = LocalDateTime.now();
    	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
    	System.out.println("дата и время: " + TDnow.format(formatter));
	}
}
