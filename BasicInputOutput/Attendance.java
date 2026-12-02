package BasicInputOutput;

import java.util.Scanner;

public class Attendance {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Total Classes:");
        int totalclasses=sc.nextInt();
        System.out.println("Enter no.of classes attended:");
        int attendedclasses=sc.nextInt();
        System.out.println("Attendance Percentage = "+(attendedclasses*100)/totalclasses+" %");
    }
}
