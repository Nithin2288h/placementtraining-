package Arrayspractice;

import java.util.Scanner;

public class arraysfour {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int[] hold = {10 , 11, 12 , 13,14};
        System.arraycopy(hold,0,arr,0,arr.length);{
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+" ");
            }
        }
    }
}
