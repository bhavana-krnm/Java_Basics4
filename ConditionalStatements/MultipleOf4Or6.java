package ConditionalStatements;

import java.util.Scanner;

public class MultipleOf4Or6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if ((num % 4 == 0 && num % 6 != 0) ||
            (num % 4 != 0 && num % 6 == 0)) {
            System.out.println("Multiple of exactly one of 4 and 6");
        } else {
            System.out.println("Not a multiple of exactly one of 4 and 6");
        }
    }
}