package StriversAtoZsheet.Arrayspractice;

import java.util.Scanner;

public class secoundlargest {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in );
    int n  = sc.nextInt();
    int[] arr = new int[n];

    for(int i = 0 ; i < n ; i++ ){
        arr[i] = sc.nextInt();
    }
    int largest =  arr[0];
    int secoundlargest = -1;

    for(int i = 1 ; i < n ; i++ ){
            if(arr[i] > largest){
            secoundlargest = largest;
            largest = arr[i];
        }else if (arr[i] > secoundlargest && arr[i] <largest){
                secoundlargest = arr[i];
            }
        }
    System.out.println(secoundlargest);


    }
}
