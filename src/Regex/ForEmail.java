package Regex;

import java.util.Scanner;

public class ForEmail {
    public static void main(String[] args) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        String email1 = "test.user@example.com";
        String email2 = "invalid-email@.com";
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        System.out.println(str.matches(regex));
        System.out.println(email1.matches(regex));
        System.out.println(email2.matches(regex)); 
    }
}
