package ConditionalStatements;

import java.util.Scanner;

public class Shipping {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter weight of parcel in kg:");
        int kg=sc.nextInt();
        double charge;
        if(kg==1){
            charge=50;
            System.out.println("Shipping Charge = Rs. "+charge);
        }
        else if(kg<=5){
            charge=100;
            System.out.println("Shipping Charge = Rs. "+charge);
        }
        else if(kg<=10){
            charge=200;
            System.out.println("Shipping Charge = Rs. "+charge);
        }
        else{
            charge=300;
            System.out.println("Shipping Charge = Rs. "+charge);
        }
    }
}
