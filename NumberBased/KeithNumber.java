package NumberBased;

import java.util.ArrayList;
import java.util.Scanner;

public class KeithNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        int temp = num;

        ArrayList<Integer> list = new ArrayList<>();

        while(temp > 0) {
            list.add(0, temp % 10);
            temp /= 10;
        }

        int sum = 0;

        while(sum < num) {

            sum = 0;

            for(int x : list)
                sum += x;

            list.remove(0);
            list.add(sum);
        }

        if(sum == num)
            System.out.println("Keith Number");
        else
            System.out.println("Not Keith Number");
    }
}