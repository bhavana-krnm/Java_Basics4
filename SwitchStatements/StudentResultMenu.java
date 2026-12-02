package SwitchStatements;

import java.util.Scanner;

public class StudentResultMenu {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        int total = m1 + m2 + m3;
        double average = total / 3.0;

        System.out.println("1.Total");
        System.out.println("2.Average");
        System.out.println("3.Grade");

        int choice = sc.nextInt();

        switch(choice) {

            case 1:
                System.out.println(total);
                break;

            case 2:
                System.out.println(average);
                break;

            case 3:
                if(average >= 90)
                    System.out.println("A");
                else if(average >= 75)
                    System.out.println("B");
                else if(average >= 50)
                    System.out.println("C");
                else
                    System.out.println("Fail");
                break;
        }
    }
}