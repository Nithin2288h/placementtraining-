package Arrayspractice;

import java.util.Arrays;
import java.util.Scanner;

public class coppyarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] copy = new int[n];
        for(int i= 0; i<n; i++){
            copy[i] = arr[i];
        }
        System.out.println("copide array: " + Arrays.toString(copy));
        sc.close();

    }
}
