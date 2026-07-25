package dayspracticejavaanddsa.day5;

import java.util.Arrays;
import java.util.Scanner;

public class roatatebyd {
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

        int[] temp = new int[d];
        //copy the d values and store in the temp
        for(int i =0 ; i< d ;i ++){
            temp[i] = arr[i];
        }
        System.out.println(Arrays.toString(temp));
        //shifting
        for(int i =d ;i  < n ;i++){
            arr[i - d] = arr[i];
        }
        //finally place the last temp variables
        for(int i = 0 ;i < d; i++){
            arr[n - d + i] = temp[i];
        }
        System.out.println(Arrays.toString(arr));
    }
}
