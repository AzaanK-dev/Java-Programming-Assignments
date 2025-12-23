import java.util.Scanner;
import java.util.Calendar;

public class Calender {
    
    // Leap year check
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0) && (year % 100 != 0 || year % 400 == 0);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter year: ");
        int year = sc.nextInt();
        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();
        
        String[] monthNames = {"January","February","March","April","May","June",
                               "July","August","September","October","November","December"};
        
        int[] daysInMonth = {31,28,31,30,31,30,31,31,30,31,30,31};
        if(month == 2 && isLeapYear(year)) {
            daysInMonth[1] = 29;
        }
        
        Calendar cal = Calendar.getInstance();
        cal.set(year, month - 1, 1);        // month is 0-indexed
        int firstDay = cal.get(Calendar.DAY_OF_WEEK);       // 1=Sun, 7=Sat
        
        System.out.println("\nCalendar for the month of " + monthNames[month-1] + ", " + year + "\n");
        System.out.println("Su  Mo  Tu  We  Th  Fr  Sa");
        
        for(int i = 1; i < firstDay; i++) {   //spaces before first day
            System.out.print("    ");
        }
        
        int totalDays = daysInMonth[month-1];
        int dayOfWeek = firstDay;
        for(int day = 1; day <= totalDays; day++) {
            System.out.printf("%2d  ", day);
            if(dayOfWeek % 7 == 0) { // Saturday, new line
                System.out.println();
            }
            dayOfWeek++;
        }
        sc.close();
    }
}