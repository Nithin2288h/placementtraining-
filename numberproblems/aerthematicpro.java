package numberproblems;


import java.util.Scanner;

public class aerthematicpro {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first term :");
        int ft = sc.nextInt();
        System.out.println("Enter the common diff: ");
        int d =sc.nextInt();
        System.out.println("Enter the no of terms: ");
        int no = sc.nextInt();
        int term = 0;
        for(int i =1 ; i < no; i++){
            term = ft + i * d;
            System.out.println(term + " ");
        }

    }
}
