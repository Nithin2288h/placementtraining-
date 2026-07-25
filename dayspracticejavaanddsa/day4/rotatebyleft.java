//rotate by the left
//input : 1 2 3 4 5
//outpput : 2 3 4 5 1

//algorithm
//crate a temp variable with the arr[0]
//for loop with i < n - 1
//arr[i] = arr[ i + 1]
//after the for loop assign the temp  to the last element of array that is arr[n - 1]
//print the array

// time complexity : O(n)
//space complexity : O(1)
package dayspracticejavaanddsa.day4;

import java.util.Arrays;
import java.util.Scanner;

public class rotatebyleft {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n ; i++){
            arr[i] = sc.nextInt();
        }
        int temp  = arr[0];
        for(int i=0 ;i < n -1 ;i ++){
            arr[i] = arr[i + 1];
        }
        arr[n - 1] = temp;
        System.out.println(Arrays.toString(arr));
    }
}
