package BasicInputOutput;

import java.util.Scanner;

public class Seconds {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter days:");
        int days=sc.nextInt();
        System.out.println("Enter hours:");
        int hours=sc.nextInt();
        System.out.println("Enter minutes:");
        int min=sc.nextInt();
        double seconds=(days*24*60*60)+(hours*60*60)+(min*60);
        System.out.println("Total Seconds of "+days+" days "+hours+" hrs "+min+" min = "+seconds+" sec");
    }
}
