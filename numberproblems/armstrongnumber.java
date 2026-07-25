package numberproblems;

import java.util.Scanner;

public class armstrongnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int lastdigit =0 ;
        int sum = 0;
        int original = n;

        while(n > 0){
        for(int i = 1; i <= n; i++) {
            lastdigit = n % 10;
            sum = sum + lastdigit * lastdigit * lastdigit;
            n = n / 10;

        }
        }
        if(sum == original){
            System.out.println("armstrong number");
        }else {
            System.out.println("not armstrong number");
        }

    }
}
