//input: 1 2 5 4 3
//output : false
//brute force: in main method it self create a array of size n and take the input values from the users to chect if the given array is sorted or not
//then use the for loop where i = 0 and i <  n -1 because tt gives index out of bound excepton  and use if condition to check if the if the current element > next element in the array if true return false
//else return true after the loop completed
//optimal solution : use and create the new class with the name issorted and then call it in the main method

//time complexty : O (n)
//space complexity : O(1)
package dayspracticejavaanddsa.day2;

import java.util.Scanner;

public class Sortedornot {
    public static void  main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();

        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        boolean result = issorted(arr, n);
        System.out.println(result);

    }
    public static boolean issorted(int[] arr ,int n){
        for(int i = 0 ; i < n  ;i ++){
            if (arr[i] > arr[ i+  1]){
                return false;
        }
    }return  true;
}
}
