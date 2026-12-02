package SwitchStatements;

import java.util.Scanner;

public class FoodOrderingSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1.Biryani");
        System.out.println("2.Pizza");
        System.out.println("3.Burger");

        int choice = sc.nextInt();
        int qty = sc.nextInt();

        switch(choice) {

            case 1:
                System.out.println(qty * 200);
                break;

            case 2:
                System.out.println(qty * 150);
                break;

            case 3:
                System.out.println(qty * 100);
                break;

            default:
                System.out.println("Invalid");
        }
    }
}