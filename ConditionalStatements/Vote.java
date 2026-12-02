package ConditionalStatements;

import java.util.Scanner;

public class Vote {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Age:");
        int age=sc.nextInt();
        if(age>=18){
            System.out.println("Eligible to vote!");
            System.out.println("Not eligible to contest in an election");
        }
        else if(age>=24){
            System.out.println("Eligible to vote!");
            System.out.println("Eligible to contest in an election");
        }
        else{
            System.out.println("Not Eligible!");
        }
    }
}
