package NumberBased;

import java.util.Scanner;

public class SumPrimeFactors {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        int sum = 0;

        for(int i = 2; i <= num; i++) {

            while(num % i == 0) {

                sum += i;

                num /= i;
            }
        }

        System.out.println(sum);
    }
}