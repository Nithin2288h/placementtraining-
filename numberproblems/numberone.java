package numberproblems;

import java.util.*;
import java.lang.*;
import java.io.*;
import java.util.Scanner;

class numberone
{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int no = sc.nextInt();
        int fact = 1;
        for(int i =  1; i <=no;i++){
            fact = fact * i;
        }
        System.out.println("Factorial value is :" + fact);

    }
}
