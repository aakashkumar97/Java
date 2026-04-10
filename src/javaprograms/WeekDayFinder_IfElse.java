package javaprograms;

import java.util.Scanner;

public class WeekDayFinder_IfElse {

    public void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please Enter Weekday Name: ");
        String day = scanner.next();

        String result = determineDay(day);
        System.out.println(result);

        scanner.close();
    }

    public String determineDay(String day) {
        if (day.equalsIgnoreCase("Sunday") || day.equalsIgnoreCase("Sun")) {
            return "Holiday";
        } else if (day.equalsIgnoreCase("Monday") || day.equalsIgnoreCase("Mon")) {
            return "1st Day of the Week";
        } else if (day.equalsIgnoreCase("Tuesday") || day.equalsIgnoreCase("Tue")) {
            return "2nd Day of the Week";
        } else if (day.equalsIgnoreCase("Wednesday") || day.equalsIgnoreCase("Wed")) {
            return "3rd Day of the Week";
        } else if (day.equalsIgnoreCase("Thursday") || day.equalsIgnoreCase("Thu")) {
            return "4th Day of the Week";
        } else if (day.equalsIgnoreCase("Friday") || day.equalsIgnoreCase("Fri")) {
            return "5th Day of the Week";
        } else if (day.equalsIgnoreCase("Saturday") || day.equalsIgnoreCase("Sat")) {
            return "6th Day of the Week";
        } else {
            return "Invalid Input! Please enter a valid weekday name.";
        }
    }

    public static void main(String[] args) {
        WeekDayFinder_IfElse finder = new WeekDayFinder_IfElse();
        finder.run();
    }
}