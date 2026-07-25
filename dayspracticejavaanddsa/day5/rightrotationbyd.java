package dayspracticejavaanddsa.day5;

import java.util.Arrays;
import java.util.Scanner;

public class rightrotationbyd {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n  = sc.nextInt();


        int[] arr = new int [n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        int d = sc.nextInt();
        d = d % n;

        int[] temp =  new int[d];
        for(int i = 0 ; i <  d ; i ++){
            temp[i] = arr[n - d +  i];
        }
        System.out.println(Arrays.toString(temp));
        for(int i = n - d - 1; i >= 0  ; i-- ){
            arr[i + d] = arr[i];
        }
        for(int i = 0 ; i <  d ; i ++){
            arr[i] = temp[i];
        }
        System.out.println(Arrays.toString(arr));
    }
}
