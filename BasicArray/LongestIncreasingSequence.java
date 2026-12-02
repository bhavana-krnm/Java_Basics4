package BasicArray;

import java.util.Scanner;

public class LongestIncreasingSequence {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = 1;
        int count = 1;

        for(int i = 1; i < n; i++) {
            if(arr[i] > arr[i - 1]) {
                count++;
            } else {
                count = 1;
            }

            if(count > max) {
                max = count;
            }
        }

        System.out.println("Longest Sequence Length = " + max);
    }
}