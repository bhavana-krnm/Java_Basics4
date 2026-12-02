package SwitchStatements;

import java.util.Scanner;

public class TrafficSignal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String signal = sc.next();

        switch(signal.toUpperCase()) {

            case "RED":
                System.out.println("STOP");
                break;

            case "YELLOW":
                System.out.println("READY");
                break;

            case "GREEN":
                System.out.println("GO");
                break;

            default:
                System.out.println("INVALID SIGNAL");
        }
    }
}