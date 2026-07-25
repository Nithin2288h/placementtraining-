package practice;
import java.util.Scanner;
public class reverse {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a String : ");
            String str = sc.nextLine();

            for (int i = str.length() - 1; i >= 0; i--) {
                // Add your logic
                System.out.print(str.charAt(i));

            }
        }
    }


