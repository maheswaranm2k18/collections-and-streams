package DateAndTime;

import java.time.LocalDate;
import java.time.Period;import java.time.chrono.ChronoLocalDateTime;
import java.time.temporal.ChronoField;

public class DateAndTime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LocalDate fromDate = LocalDate.of(1998, 8, 05);
		LocalDate toDate = LocalDate.of(2022, 8, 05);
		Period period = Period.between(fromDate, toDate);
		System.out.println(period.getYears());
		System.out.println("Number of months : "+24*12);
		System.out.println("Number of days : "+(365*24+5)); //number of days
		System.out.println("Number of hours : "+8765*24);
		System.out.println("Number of minutes : "+210360*60);
		System.out.println("Number of seconds : "+12621600*60);

	}

}
