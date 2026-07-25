import java.util.Scanner;

public class switchcase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The alphabet");
        String choice = sc.nextLine();
        switch(choice.toUpperCase()) {
            case "JANUARY" ,"FEBRUARY" ,"MARCH":
                System.out.println("Spring");
                break;
            case "APRIL" , "MAY" ,"JUNE":
                System.out.println("Summer");
                break;
            case "JULY", "AUGUST" , "SEPTEMBER":
                System.out.println("Rainy");
                break;
            case "OCTUBER","NOVEMBER","DECEMBER":
                System.out.println("Winter");
                break;

            default:
                System.out.println("Invalid choice");
                break;


        }
    }
}
