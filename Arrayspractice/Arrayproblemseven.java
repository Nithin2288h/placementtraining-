package Arrayspractice;

import java.util.Scanner;

public class Arrayproblemseven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i= 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        // Add your logic here

        int count = 0;
        // Add your logic here
        for(int i= 0;i<n;i++){
            if(arr[i] % 2 == 0){
                count++;
            }
        }

        // Add your logic here
        System.out.println("Even number count: " + count);

        sc.close();
    }
}
