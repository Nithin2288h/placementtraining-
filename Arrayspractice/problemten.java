package Arrayspractice;

import java.util.Scanner;

public class problemten {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int largest = Integer.MIN_VALUE;
        int secoundLargest = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            if(arr[i] > largest){
                secoundLargest = largest;
                largest = arr[i];
            }else if(arr[i] > secoundLargest && arr[i] != largest){
                secoundLargest = arr[i];
            }
        }
        if(secoundLargest == Integer.MIN_VALUE){
            System.out.println("NO secound largest element exists");
        }else{
            System.out.println(secoundLargest);
        }

    }
}
