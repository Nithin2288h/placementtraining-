package numberproblems;

import java.util.Scanner;

public class narmstrongnumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int no = sc.nextInt();

        for (int i = 100; i <= no; i++) {

            int sum = 0;
            int m = i;
            String str = String.valueOf(i);

            while (m > 0) {
                int a = m % 10;
                sum += (int) Math.pow(a, str.length());
                m /= 10;
            }

            if (sum == i) {
                System.out.println(i);
            }
        }
    }
}