package Arrayspractice;

import java.util.Scanner;

public class threedarrays {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr [][][] = new int[n][n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                for(int k=0;k<n;k++){
                    arr[i][j][k]=sc.nextInt();
                }
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.println("layer " + i);
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}
