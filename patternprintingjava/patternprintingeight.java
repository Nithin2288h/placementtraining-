//        A
//        A B
//        A B C
//        A B C D
//        A B C D E
package patternprintingjava;

import java.util.Scanner;

public class patternprintingeight {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i = 1; i <= n; i++){
            for(char c = 'A' ; c  < 'A' +  i ; c ++){
                System.out.print(c + " ");
            }
            System.out.println();
        }

    }
}
