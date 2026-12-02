package BasicArray;

import java.util.ArrayList;
import java.util.Scanner;

public class AlternatePositiveNegative {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            if(arr[i] >= 0)
                pos.add(arr[i]);
            else
                neg.add(arr[i]);
        }

        int i = 0;
        int j = 0;

        while(i < pos.size() || j < neg.size()) {

            if(i < pos.size())
                System.out.print(pos.get(i++) + " ");

            if(j < neg.size())
                System.out.print(neg.get(j++) + " ");
        }
    }
}
