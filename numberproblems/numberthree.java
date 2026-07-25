//multiply of digits
//input :  1234
//op : 10
//convert negative input as possible
package numberproblems;

import java.util.Scanner;

public class numberthree {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int no = sc.nextInt();
        int number =Math.abs(no);
        int sum = 0;
        while(number > 0){
        for(int i = 1; i <= no; i++) {
            sum =  sum + (number % 10);
            number = number/10;

        }
            System.out.println(sum);


        }


    }
}
