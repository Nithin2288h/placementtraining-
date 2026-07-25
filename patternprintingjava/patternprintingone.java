package patternprintingjava;

//pattern
//1
//12
//123
//1234
import java.util.Scanner;

public class patternprintingone {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int no =  sc.nextInt();

        for(int i=1; i <= no; i++){ // first for loop desides nummber of rows
            for(int j=1; j <= i; j++){ // inner loop decides number of columns
                System.out.print(j +""); // what to print
            }
            System.out.println();
        }
        sc.close();
    }
}
