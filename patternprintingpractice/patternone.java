package patternprintingpractice;

import java.util.Scanner;

public class patternone {
    static Scanner sc  = new Scanner(System.in);
    public static void main(String [] args){
        patternones();
        pattern2();
        pattern3();


    }
    public static void patternones(){
        System.out.println("simple right angled pyramid:");
        int n = sc.nextInt();
         for(int r = 1 ; r <= n; r++){
             for(int c = 1 ; c  <= r; c ++){
                 System.out.print("* ");
             }
             System.out.println();

         }
    }
    public static void pattern2(){
        System.out.println("box with full filled:");
        int n = sc.nextInt();
        for(int r = 1 ; r <= n ; r ++){
            for(int c = 1 ; c<= n ; c++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void pattern3(){
        System.out.println("reverse of 1st triangle:");
        int n = sc.nextInt();
        for(int r = 1 ; r <= n ; r++){
            for(int c = 1 ; c <= n + 1 - r ; c++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

}
