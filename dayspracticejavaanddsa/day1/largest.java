//input : 5
//        4 5 6 7 8
//output : 8

//Brute force : try to sort the array and return the last element but the time complexity become O(n log n)
// optimal solution : create a local largest variable and through looping itreate the every element and compare present element with all the other elements in the array and return the largest elemnt

//time complexity : O(n)
//sapce complexity : O(1)
package dayspracticejavaanddsa.day1;
import java.util.Scanner;

public class largest {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] arr = new int[n];

    for(int i =0 ;i < n ;i ++) {
        arr[i] = sc.nextInt();
    }
    int largest =arr[0];
    for(int i =0 ;i < n ; i++)
    {
        if(arr[i] > largest){
            largest = arr[i];
        }

    }
    System.out.println(largest);
    }

}
