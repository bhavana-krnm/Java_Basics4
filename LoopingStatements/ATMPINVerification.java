package LoopingStatements;

import java.util.Scanner;

public class ATMPINVerification {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int correctPin = 1234;

        for(int i = 1; i <= 3; i++) {

            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            if(pin == correctPin) {
                System.out.println("Access Granted");
                return;
            }
            else {
                System.out.println("Wrong PIN");
            }
        }

        System.out.println("Card Blocked");
    }
}