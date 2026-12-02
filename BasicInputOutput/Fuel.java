package BasicInputOutput;

import java.util.Scanner;

public class Fuel {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter distance:");
        double distance=sc.nextDouble();
        System.out.println("Enter mileage per litre:");
        double mileage=sc.nextDouble();
        System.out.println("Enter fuel price per litre"); 
        double price=sc.nextDouble();
        double fuelRequired=distance/mileage;
        System.out.println("Fuel Required:"+fuelRequired+" litres");
        double fuelCost=fuelRequired*price;
        System.out.println("Fuel Cost: Rs."+fuelCost);
    }
}
