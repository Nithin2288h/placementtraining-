package numberproblems;

import java.util.Scanner;

public class practice {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.println("Enter noo:");
        int no = sc.nextInt();
        int n = 1;
        boolean flag = false;

        while (true){
            int fnum = n * (n + 1) / 2;
            System.out.println(fnum+ " " );
            if(fnum == no){
                flag = true;
                break;
            }else if(fnum > no) {
                break;
            }
            n++;
        }
        if(flag){
            System.out.println("n " + no + " can form triangle");
        }else {
            System.out.println("n " + no + " cannot form triangle");
        }

    }
}
