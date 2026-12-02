package BasicInputOutput;

import java.util.Scanner;

public class Network {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter data in MB:");
        double mb=sc.nextDouble();
        System.out.println("Enter data in KB:");
        double kb=sc.nextDouble();
        double mbtogb=mb/1024.0;
        double kbtogb=kb/(1024.0*1024.0);
        System.out.println("MB to GB = "+mbtogb);
        System.out.println("KB to GB = "+kbtogb);
    }
}
