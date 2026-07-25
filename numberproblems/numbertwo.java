
//fabinocciee series
package numberproblems;

import java.util.Scanner;

public class numbertwo {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int no = sc.nextInt();
        int f1 = 0; int f2 = 1 ; int f3 = 0;
        for(int i =  1; i <=no;i++) {
            f3 = f1 + f2;
            System.out.println(f3 + " ");
            f1 = f2;
            f2 = f3;
        }

    }
}
