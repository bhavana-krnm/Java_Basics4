package BasicInputOutput;

import java.util.Scanner;

public class BankBalance {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter principle:");
        double p=sc.nextDouble();
        System.out.println("Enter Rate of interest per year:");
        double r=sc.nextDouble();
        System.out.println("Enter time period in years:");
        int t=sc.nextInt();
        double si=(p*t*r)/100;
        double balance=si+p;
        System.out.println("Final Bank balance = "+balance);
    }
}
