package LoopingStatements;

import java.util.Scanner;

public class Series2_6_12_20 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for(int i = 1; i <= n; i++) {
            System.out.print(i * (i + 1) + " ");
        }
    }
}