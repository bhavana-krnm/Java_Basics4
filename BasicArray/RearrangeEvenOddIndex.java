package BasicArray;

import java.util.Arrays;
import java.util.Scanner;

public class RearrangeEvenOddIndex {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        for(int i = 1; i < n; i += 2) {

            int temp = arr[i];
            arr[i] = arr[i - 1];
            arr[i - 1] = temp;
        }

        for(int num : arr) {
            System.out.print(num + " ");
        }
    }
}