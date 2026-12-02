package BasicInputOutput;

import java.util.Scanner;

public class Balance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Available Amount:");
        double amount = sc.nextDouble();

        System.out.println("Enter Product 1 Price:");
        double p1 = sc.nextDouble();

        System.out.println("Enter Product 2 Price:");
        double p2 = sc.nextDouble();

        System.out.println("Enter Product 3 Price:");
        double p3 = sc.nextDouble();

        double totalCost = p1 + p2 + p3;
        double remainingBalance = amount - totalCost;

        System.out.println("Remaining Balance = " + remainingBalance);
    }
}