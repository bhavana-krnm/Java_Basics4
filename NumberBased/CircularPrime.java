package NumberBased;

import java.util.Scanner;

public class CircularPrime {

    static boolean isPrime(int n) {

        if(n < 2)
            return false;

        for(int i = 2; i <= Math.sqrt(n); i++) {

            if(n % i == 0)
                return false;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        String str = String.valueOf(num);

        boolean flag = true;

        for(int i = 0; i < str.length(); i++) {

            String rotated = str.substring(i) + str.substring(0, i);

            if(!isPrime(Integer.parseInt(rotated))) {
                flag = false;
                break;
            }
        }

        if(flag)
            System.out.println("Circular Prime");
        else
            System.out.println("Not Circular Prime");
    }
}