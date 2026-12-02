package ConditionalStatements;

import java.util.Scanner;

public class OvertimePayment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hours worked: ");
        int hours = sc.nextInt();

        System.out.print("Enter overtime rate per hour: ");
        double rate = sc.nextDouble();

        if (hours > 40) {
            double payment = (hours - 40) * rate;
            System.out.println("Overtime Payment = " + payment);
        } else {
            System.out.println("No Overtime");
        }
    }
}