package ConditionalStatements;

import java.util.Scanner;

public class Quadratic {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a:");
        double a=sc.nextDouble();
        System.out.println("Enter b:");
        double b=sc.nextDouble();
        System.out.println("Enter c:");
        double c=sc.nextDouble();
        double discriminant=(b*b)-(4*a*c);
        if(discriminant>0){
            System.out.println("Real and distinct roots");
        }
        else if(discriminant==0){
            System.out.println("Real and Equal roots");
        }
        else{
            System.out.println("Imaginary Roots");
        }
    }
}
