package NumberBased;

import java.util.Scanner;

public class KaprekarNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int square = num * num;
        String str = String.valueOf(square);

        for(int i = 1; i < str.length(); i++) {

            int left = Integer.parseInt(str.substring(0, i));
            int right = Integer.parseInt(str.substring(i));

            if(right != 0 && left + right == num) {
                System.out.println("Kaprekar Number");
                return;
            }
        }

        if(num == 1)
            System.out.println("Kaprekar Number");
        else
            System.out.println("Not Kaprekar Number");
    }
}