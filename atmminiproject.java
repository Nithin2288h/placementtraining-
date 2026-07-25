import java.util.Scanner;

public class atmminiproject {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welocome________________");
        System.out.println("Enter principle amount : ");
        int n = sc.nextInt();

        int choice;

        do {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter deposit amount: ");
                    int addamount = sc.nextInt();
                    n += addamount;
                    System.out.println("Updated Balance: " + n);
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    int takeamount = sc.nextInt();

                    if (takeamount <= n) {
                        n -= takeamount;
                        System.out.println("Updated Balance: " + n);
                    } else {
                        System.out.println("Insufficient Balance");
                    }
                    break;

                case 3:
                    System.out.println("Current Balance: " + n);
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);
    }
}