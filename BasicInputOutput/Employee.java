package BasicInputOutput;

import java.util.Scanner;

public class Employee {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter login hour and min:");
        int loginhour=sc.nextInt();
        int loginmin=sc.nextInt();
        System.out.println("Enter logout hour and min(24-format):");
        int logouthour=sc.nextInt();
        int logoutmin=sc.nextInt();
        int logintime=loginhour*60+loginmin;
        int logouttime=logouthour*60+logoutmin;
        int min=logouttime-logintime;
        int hour=min/60;
        int minutes=min%60;
        System.out.println("Working hours with minutes = "+hour+" hr "+minutes+" min");
    }
}
