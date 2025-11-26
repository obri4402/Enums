import java.text.DateFormat;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        Day[] daysArray = new Day[0]; // empty array

        /*
        System.out.println(day);
        System.out.println(day.getDayNumber()); // Number of the day in ENUM

         */

        System.out.println("1. MONDAY" +
                "\n2. TUESDAY" +
                "\n3. WEDNESDAY" +
                "\n4. THURSDAY" +
                "\n5. FRIDAY" +
                "\n6. SATURDAY" +
                "\n7. SUNDAY");

        System.out.print("\nWhat day today? " +
                "(choose a number of the day today): ");
        int choose = scanner.nextInt();

        Day selectedDay = null;

        for (Day day : Day.values()) {
            if (day.getDayNumber() == choose){
                selectedDay = day;
                break;
            }
        }
        if (selectedDay != null) {

            switch (selectedDay) {
                case MONDAY,
                     TUESDAY,
                     WEDNESDAY,
                     THURSDAY,
                     FRIDAY -> System.out.println("Today is WEEKDAY");
                case SATURDAY,
                     SUNDAY -> System.out.println("Today is WEEKEND");
            }
        }
        else {
            System.out.println("Invalid day selection!");
        }
    }
}
