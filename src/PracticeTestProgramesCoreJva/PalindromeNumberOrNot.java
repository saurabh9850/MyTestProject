package PracticeTestProgramesCoreJva;

import java.util.Scanner;

public class PalindromeNumberOrNot {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int num=s.nextInt();
        int temp=num;
        int rev=0;
        while(num>0)
        {
            int n=num%10;
            rev=rev*10+n;
            num=num/10;

        }
        if(temp==rev)
            System.out.println("Yes");
        else
            System.out.println("NotPalindrome");

    }
}
