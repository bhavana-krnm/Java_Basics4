package BasicArray;

import java.util.HashMap;
import java.util.Scanner;

public class LongestSubarrayTargetSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target sum: ");
        int target = sc.nextInt();

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLength = 0;

        for(int i = 0; i < n; i++) {

            sum += arr[i];

            if(sum == target)
                maxLength = i + 1;

            if(map.containsKey(sum - target))
                maxLength = Math.max(maxLength, i - map.get(sum - target));

            if(!map.containsKey(sum))
                map.put(sum, i);
        }

        System.out.println("Longest Length = " + maxLength);
    }
}