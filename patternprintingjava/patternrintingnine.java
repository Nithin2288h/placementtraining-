package patternprintingjava;

import java.util.Scanner;

public class patternrintingnine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for(int j = i; j <= n; j++) {
                if((i+j)%2==0){
                    System.out.println();
                }


            }
            System.out.println();

        }
    }
}
