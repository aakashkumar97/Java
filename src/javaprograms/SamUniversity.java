package javaprograms;

import java.util.Scanner;

public class SamUniversity {

    public void marksAlgorithm() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please Enter your marks: ");
        int input = scanner.nextInt();

        String result = processMarks(input);
        System.out.println(result);

        scanner.close();
    }

    public String processMarks(int input) {
        int marks;
        if (input < 35) {
            marks = input + 5;
            return String.valueOf(marks);
        } else if (input <= 50) {
            if (input % 2 == 0) {
                marks = input - 5;
            } else {
                marks = input * 5;
            }
            return String.valueOf(marks);
        } else {
            return "Invalid Input! Please enter marks below 50.";
        }
    }

    public static void main(String[] args) {
        SamUniversity obj = new SamUniversity();
        obj.marksAlgorithm();
    }
}