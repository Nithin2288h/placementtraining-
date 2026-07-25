package practice;
import java.util.Scanner;
public class uppercaseandlowercase {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        int upper = 0;
        int lower = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);
            if(ch >= 'A' && ch <= 'Z'){
                upper++;
            }else if(ch >= 'a' && ch <= 'z'){
                lower++;
            }

            // Add your logic
        }

        System.out.println("Uppercase : " + upper);
        System.out.println("Lowercase : " + lower);
    }
}
