import java.util.Scanner;

public class table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int no = sc.nextInt();
        int tab = sc.nextInt();
        for(int i = 1; i < no; i++){
            int table = no * i ;
            System.out.println(table);
        }
    }
}
