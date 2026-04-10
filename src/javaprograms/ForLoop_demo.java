package javaprograms;

import java.util.Scanner;

public class ForLoop_demo {

    public void loop() {
        Scanner scn = new Scanner(System.in);
        System.out.print("Please enter your name: ");
        String name = scn.next();
        for (int i = 1; i <= 10; i++) {
            System.out.println(name + " " + i);
        }
        scn.close();
    }

    public static void main(String[] args) {
        ForLoop_demo obj = new ForLoop_demo();
        obj.loop();
    }
}

