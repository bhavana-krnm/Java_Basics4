package ConditionalStatements;

import java.util.Scanner;

public class MobileRecharge {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.println("Select Plan:");
        System.out.println("1. Rs.199");
        System.out.println("2. Rs.399");
        System.out.println("3. Rs.599");
        System.out.println("Enter Plan:");
        int plan = sc.nextInt();

        double amount;

        if (plan == 1) {
            amount = 199;
        } 
        else if (plan == 2) {
            amount = 399;
        } 
        else {
            amount = 599;
        }

        double tax = (amount * 18) / 100;
        double finalAmount = amount + tax;

        System.out.println("Plan Amount = Rs. " + amount);
        System.out.println("Tax = Rs. " + tax);
        System.out.println("Final Recharge Amount = Rs. " + finalAmount);
    }
}
