package PracticeTestProgramesCoreJva;

import java.util.Scanner;

public class PrintTable {
    public static void main(String[] args) {
        System.out.println("Enter Number:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        for(int i=1;i<=10;i++)
        {
            System.out.println(n*i);
        }
    }
}
