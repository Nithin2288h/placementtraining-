//program 15
//pell number sequence
//Rules
//first number 1
//secound number 2
//next number = 2 * p - 1+ p - 2
//             = 2 * previous number + Secound previous number

//0 1 2 3 4 5 6 7 8 9 10
//1 2 5 12 29



package numberproblems;

import java.util.Scanner;

public class practicetwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n  =  sc.nextInt();
        int p = 0;
        if(n == 0){
            p =0 ;
        }else if(n == 1){
            p = 1;
        }else{
            int first  =0 ;
            int seconund  = 1;
            for(int i = 2; i< n;i++){
                p = 2 *  seconund + first;
                first = seconund;
            }
        }


    }
}
