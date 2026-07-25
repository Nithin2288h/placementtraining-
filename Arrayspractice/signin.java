//Exercise: User Signup and Login System (Java)
//Create a Java program that performs the following tasks:
//Create a Signup screen that allows n users to register.
//
//        > Accept the following details:
//Username , Password (input should be hidden/invisible using Console.readPassword()).
//        > Encrypt the password before storing it.
//
//Create a Login screen.
//        > Accept the username and password (password should again be hidden).
//        > Encrypt the entered password (or decrypt the stored password, based on your implementation) and validate the credentials.
//
//        > If both the username and password match, display: Login Successful
//> Otherwise, display: Invalid Username or Password
//
//Requirements:
//
//Use arrays to store user details.
//Do not store passwords in plain text.
//Implement simple password encryption and decryption logic.
//Use loops and conditional statements for validation.
//Allow login only after all users have completed the signup process.
//====================================================================================
package Arrayspractice;

import java.io.Console;
import java.util.Scanner;

public class signin {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("\t\t----------- Sign Up ----------- ");
        System.out.print("Enter No : ");
        int no=sc.nextInt();
        String uname[]=new String[no];
        String pass[]=new String[no];
        Console console = System.console();
        for(int i=0;i<no;i++)
        {
            System.out.print("Enter Username " + (i+1) + ":");
            uname[i]=sc.next();
            char[] word = console.readPassword("Enter password: ");
            String s=new String(word);
            String decoded= "";
            for (int j = 0; j < s.length(); j++) {
                char ch=s.charAt(j);
                ch=(char)(ch-5);
                decoded+=ch;
            }
            pass[i]=decoded;
        }
        for(int i=0;i<no;i++)
        {
            System.out.println(uname[i] + " - " + pass[i]);
        }
    }}




