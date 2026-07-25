package Arrayspractice;

import java.util.Scanner;

public class arrayproblemsix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        // Add your logic here
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int count = 0;
        for (int i = 0; i < n; i++) {

        }


        System.out.println("Even number count: " + count);
        sc.close();
    }
}
