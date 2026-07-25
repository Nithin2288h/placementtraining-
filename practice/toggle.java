package practice;

import java.util.Scanner;

public class toggle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                System.out.println((char) ch+ 32);
            }if(ch >= 'a' && ch <= 'z'){

                System.out.println((char) ch - 32);
            }else{
                System.out.println(ch);
            }
        }
    }
}
