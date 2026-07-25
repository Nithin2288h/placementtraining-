// TCS NQT question
// consider the following series
//1,2,1,3,2,5,3,7,5,11,8,13,13,17,....
package tcsquestions;

import java.util.Scanner;

public class questionOne {

    // Fibonacci
    static int fibonacci(int n) {
        if (n == 1 || n == 2)
            return 1;

        int a = 1, b = 1;

        for (int i = 3; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    // Prime
    static int prime(int n) {
        int count = 0;
        int num = 2;

        while (true) {
            boolean isPrime = true;

            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                count++;
                if (count == n)
                    return num;
            }

            num++;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int position = sc.nextInt();

        if (position % 2 != 0) {
            System.out.println(fibonacci((position + 1) / 2));
        } else {
            System.out.println(prime(position / 2));
        }
        sc.close();
    }
}
