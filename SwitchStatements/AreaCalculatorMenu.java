package SwitchStatements;

import java.util.Scanner;

public class AreaCalculatorMenu {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1.Square");
        System.out.println("2.Circle");
        System.out.println("3.Rectangle");
        System.out.println("4.Trapezium");

        int choice = sc.nextInt();

        switch(choice) {

            case 1:
                int side = sc.nextInt();
                System.out.println(side * side);
                break;

            case 2:
                double r = sc.nextDouble();
                System.out.println(3.14 * r * r);
                break;

            case 3:
                int l = sc.nextInt();
                int b = sc.nextInt();
                System.out.println(l * b);
                break;

            case 4:
                int a = sc.nextInt();
                int c = sc.nextInt();
                int h = sc.nextInt();
                System.out.println(((a + c) * h) / 2.0);
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}