package NumberBased;

import java.util.Scanner;

public class NextPalindrome {

    static boolean isPalindrome(int n) {

        int temp = n;
        int rev = 0;

        while(temp > 0) {

            rev = rev * 10 + temp % 10;

            temp /= 10;
        }

        return rev == n;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        num++;

        while(!isPalindrome(num)) {
            num++;
        }

        System.out.println(num);
    }
}