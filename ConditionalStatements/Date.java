package ConditionalStatements;

import java.util.Scanner;

public class Date {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Day:");
        int day = sc.nextInt();

        System.out.println("Enter Month:");
        int month = sc.nextInt();

        System.out.println("Enter Year:");
        int year = sc.nextInt();

       if (month == 2) {
        if ((year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))
            && day >= 1 && day <= 29) {
        System.out.println("Valid Date");
    }
    else if (day >= 1 && day <= 28) {
        System.out.println("Valid Date");
    }
    else {
        System.out.println("Invalid Date");
    }
}
        else if (month == 4 || month == 6 || month == 9 || month == 11) {
            if (day >= 1 && day <= 30) {
                System.out.println("Valid Date");
            } else {
                System.out.println("Invalid Date");
            }
        }
        else if (month >= 1 && month <= 12) {
            if (day >= 1 && day <= 31) {
                System.out.println("Valid Date");
            } else {
                System.out.println("Invalid Date");
            }
        }
        else {
            System.out.println("Invalid Date");
        }
    }
}