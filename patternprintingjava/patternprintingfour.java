//pattern
//         1
//        1 2
//       1 2 3
//      1 2 3 4
//     1 2 3 4 5
        package patternprintingjava;

import java.util.Scanner;

public class patternprintingfour {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
         for(int i =1; i<=n ; i++){
             for(int j = i; j <= n; j++){
                 System.out.print(" ");
             }for(int s = 1; s <= i;s++){
                 System.out.print(s+" ");
             }
             System.out.println();
         }
    }
}
