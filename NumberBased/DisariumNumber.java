package NumberBased;

import java.util.Scanner;

public class DisariumNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        int temp = num;
        int digits = String.valueOf(num).length();

        int sum = 0;

        while(temp > 0) {

            int digit = temp % 10;

            sum += Math.pow(digit, digits);

            digits--;

            temp /= 10;
        }

        if(sum == num)
            System.out.println("Disarium Number");
        else
            System.out.println("Not Disarium Number");
    }
}