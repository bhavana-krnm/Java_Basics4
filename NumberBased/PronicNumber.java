package NumberBased;

import java.util.Scanner;

public class PronicNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        boolean flag = false;

        for(int i = 0; i * (i + 1) <= num; i++) {

            if(i * (i + 1) == num) {
                flag = true;
                break;
            }
        }

        if(flag)
            System.out.println("Pronic Number");
        else
            System.out.println("Not Pronic Number");
    }
}