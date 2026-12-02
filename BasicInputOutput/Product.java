package BasicInputOutput;

import java.util.Scanner;

public class Product {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter old price of product:");
        double oldprice=sc.nextDouble();
        System.out.println("Enter new price of product:");
        double newprice=sc.nextDouble();
        double perIncrease=(newprice-oldprice)*100/oldprice;
        System.out.println("Percentage increase in a product's price = "+perIncrease);
    }
}
