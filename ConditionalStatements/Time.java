package ConditionalStatements;

import java.util.Scanner;

public class Time {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Time in hours and min: ");
        int hr=sc.nextInt();
        int min=sc.nextInt();
        if(hr>=0&&hr<=23&&min>=0&&min<=59)
            System.out.println("Valid Time");
        else
        System.out.println("Invalid Time");
    }
}
