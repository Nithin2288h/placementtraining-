//multiply of digits
//input :  1234
//op : 10
//convert negative input as possible
package numberproblems;

import java.util.Scanner;

public class numberfour {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int no = sc.nextInt();
        int number =Math.abs(no);
        int mul = 1;
        while(no > 0) {

            mul = mul * (no % 10);
            no = no / 10;

        }
            System.out.println(mul);





    }
}
