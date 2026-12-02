package NumberBased;

import java.util.Scanner;

public class LargestPrimeDigit {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        int max = -1;

        while(num > 0) {

            int digit = num % 10;

            if(digit == 2 || digit == 3 || digit == 5 || digit == 7) {

                if(digit > max)
                    max = digit;
            }

            num /= 10;
        }

        System.out.println(max);
    }
}