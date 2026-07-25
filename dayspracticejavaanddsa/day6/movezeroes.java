//input: [1 ,0 ,2, 0 ,3]
//output:[1 ,2 ,3 ,0 ,0]

//use two pointers
//create a variable i = 0
//use for loop with j and if arr[j] != 0 then swap(arr[i] , arr[j]) and incremnet i ++
//print array

//time complexity : O(n)
//space complexity : O(1)

package dayspracticejavaanddsa.day6;
import java.util.Arrays;
import java.util.Scanner;

public class movezeroes {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        int[]  arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        int  i = 0;
        for(int j=0;j<n;j++){
            if(arr[j] !=0){
                swap(arr ,i, j);
                i++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    public static void swap(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
}
