package BasicInputOutput;

import java.util.Scanner;

public class Restaurant {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num of people:");
        int a=sc.nextInt();
        System.out.println("Enter total restaurant bill:");
        double bill=sc.nextDouble();
        System.out.println("Each member should pay: Rs."+(bill/a));
    }
}
