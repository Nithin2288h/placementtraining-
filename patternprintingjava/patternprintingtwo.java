//pattern
//1
//23
//456
//78910
package patternprintingjava;

import java.util.Scanner;

public class patternprintingtwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int no =  sc.nextInt();
        int a= 1;

        for(int i=1; i <= no; i++){ // first for loop desides nummber of rows
            for(int j=1; j <= i; j++){ // inner loop decides number of columns
                System.out.print(a++ +""); // what to print
            }
            System.out.println();
        }
        sc.close();
    }
}
