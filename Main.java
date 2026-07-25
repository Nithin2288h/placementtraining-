import java.util.Scanner;
class Main{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the character:");
        char ch = sc.next().charAt(0);
        int as = ch;
        if(as >= 56 && as <= 90){
            System.out.println("character is " + ch + " Is capital Letter");
        }
        if(as >= 97 && as <= 122){
            System.out.println("character is " + ch + " Is Small Letter");
        }
        if(as >= 48 && as <= 57){
            System.out.println("character is " + ch + " Is Number");
        }
        if(as >= 1 && as <= 32){
            System.out.println("character is " + ch + " Is Non printable Character");
        }
        else{
            System.out.println("invalid character");
        }

    }
}