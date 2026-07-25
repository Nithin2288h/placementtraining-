//pattern
//1
//23
//456
//78910
//78910
//456
//23
//1

package patternprintingjava;

import java.util.Scanner;

public class patterprintingthree {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        for (int i=1; i<=n;i++)
            {
            for (int j=1; j<=i;j++)
            {
                System.out.print(j+ " ");
            }
            }
    }
}
