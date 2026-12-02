package BasicArray;

import java.util.Scanner;

public class SmallestMissingPositive {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        boolean[] present = new boolean[1001];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            if(arr[i] > 0 && arr[i] <= 1000)
                present[arr[i]] = true;
        }

        for(int i = 1; i <= 1000; i++) {
            if(!present[i]) {
                System.out.println(i);
                break;
            }
        }
    }
}