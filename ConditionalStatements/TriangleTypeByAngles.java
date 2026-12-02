package ConditionalStatements;

import java.util.Scanner;

public class TriangleTypeByAngles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first angle: ");
        int a = sc.nextInt();

        System.out.print("Enter second angle: ");
        int b = sc.nextInt();

        System.out.print("Enter third angle: ");
        int c = sc.nextInt();

        if (a + b + c == 180) {
            if (a < 90 && b < 90 && c < 90) {
                System.out.println("Acute Triangle");
            } else if (a == 90 || b == 90 || c == 90) {
                System.out.println("Right Triangle");
            } else {
                System.out.println("Obtuse Triangle");
            }
        } else {
            System.out.println("Not a Valid Triangle");
        }
    }
}