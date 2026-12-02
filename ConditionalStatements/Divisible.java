package ConditionalStatements;

import java.util.Scanner;

public class Divisible {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num:");
        int num=sc.nextInt();
        if(num%3==0&&num%7==0){
            System.out.println(num+" is divisible by both 3 and 7");
        }
        else if(num%3==0){
            System.out.println(num+" is divisible by 3");
        }
        else if(num%7==0){
            System.out.println(num+" is divisible by 7");
        }
        else{
            System.out.println("Not divisible by 3 and 7");
        }
    }
}
