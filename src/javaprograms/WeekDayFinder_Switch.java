package javaprograms;

import java.util.Scanner;

public class WeekDayFinder_Switch {

    public void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please Enter Weekday Name: ");
        String input = scanner.next();
        this.determineDay(input);
        scanner.close();
    }

    public void determineDay(String day) {
        day = day.toLowerCase();
        switch(day) {
            case "sunday" : case "sun": System.out.println("Holiday!"); break;
            case "monday" : System.out.println("1st Day of the Week");
            case "tuesday" : System.out.println("2nd Day of the Week");
            case "thursday" : System.out.println("4th Day of the Week");
            case "friday" : System.out.println("5th Day of the Week");
            case "saturday" : System.out.println("6th Day of the Week");
            default : System.out.println("Invalid Input! Please enter a valid day name.");
        }
    }

    public static void main(String[] args) {
        WeekDayFinder_Switch finder = new WeekDayFinder_Switch();
        finder.run();
    }
}