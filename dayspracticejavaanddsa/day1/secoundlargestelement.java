//input :  1 5 4 6 2 3
//output : 5

//Brute forece : we can sort the arrays first using Arrays.sort(arr) and we can return the secound largest element that is arr[i -1]
//but it has the O(n log n ) time complexity
//optimal solution : initilize the tow variables with largest =  arr[i] and secoundlargest = -1 and through the loop use if condition to check weather the current element is larger than the elemnet present in the larget varaible
//if the arr[i] is greater assign the secound largest as the largest and largest as arr[i]
//use an else if condition as aarr[i] > secound largest and arr[i] < largest then assign the secound largest as secound larget = arr[i]
//after this print the secound largest

//time complexity : O(n)
//space complexity : O(1)
package dayspracticejavaanddsa.day1;

import java.util.Scanner;

public class secoundlargestelement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int [] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int largest =arr[0];
        int secoundlargest = -1;
        for(int i =0 ;i < n ;i ++){
            if(arr[i ]>  largest){
                secoundlargest =largest;
                largest = arr[i];
            }else if (arr[i ]>   secoundlargest && arr[i] < largest){
                secoundlargest = arr[i];
            }
        }
    }
}
