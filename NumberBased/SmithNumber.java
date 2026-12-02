package NumberBased;

import java.util.Scanner;

public class SmithNumber {

    static int digitSum(int n) {

        int sum = 0;

        while(n > 0) {
            sum += n % 10;
            n /= 10;
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        int temp = num;
        int factorSum = 0;

        for(int i = 2; i <= temp; i++) {

            while(temp % i == 0) {
                factorSum += digitSum(i);
                temp /= i;
            }
        }

        if(digitSum(num) == factorSum)
            System.out.println("Smith Number");
        else
            System.out.println("Not Smith Number");
    }
}