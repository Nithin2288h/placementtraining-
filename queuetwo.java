import java.util.Scanner;

public class queuetwo{
    public static void main(String[] args){
        queuesone ob = new  queuesone();
        Scanner sc = new Scanner(System.in);

        do{
            System.out.println("Menu");
            System.out.println("1.ENQUEUE");
            System.out.println("2.DEQUEUE");
            System.out.println("3.DISPLAY");
            System.out.println("4.ISEMPTY");
            System.out.println("5.PEEK");
            System.out.println("6.EXIT");
            System.out.println("Enter your choice");

            switch (sc.nextInt()){
                case 1:
                    System.out.println("Enter the value");
                    break;
                case 2:
                    System.out.println(ob.dequeue());
                    break;
                    case 3:
                        ob.display();
                        break;
                case 4:

                    break;
                    case 5:
                        break;
                        case 6:
                            System.exit(0);
                            break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
            System.out.print("Do you want to continue ? (1 for yes/ 0 for no) : " );

        }while(sc.nextInt() == 1);

    }
}
