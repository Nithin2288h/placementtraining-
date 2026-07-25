import java.util.Scanner;

public class increment {
    public static void main(String[] args) {
        int i =0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no : ");
        int no  = sc.nextInt();
        for(;i++<no;){
            System.out.println( "" + i);
        }
    }
}
