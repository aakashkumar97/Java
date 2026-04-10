package javaprograms;

import java.util.Scanner;

public class Table_demo {

    public void table(){
        Scanner scn=new Scanner(System.in);
        System.out.print("Enter a number to print its table: ");
        int number=scn.nextInt();
        for (int i=1;i<=10;i++){
            System.out.println(number*i);
        }
        scn.close();
    }

    public static void main(String[] args) {
        Table_demo obj=new Table_demo();
        obj.table();
    }
}