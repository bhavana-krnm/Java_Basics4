package NumberBased;

import java.util.Scanner;

public class FactorPairs {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        for(int i = 1; i <= Math.sqrt(num); i++) {

            if(num % i == 0) {

                System.out.println(i + " x " + (num / i));
            }
        }
    }
}