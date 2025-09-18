package PracticeTestProgramesCoreJva;

import java.util.Scanner;

public class PrintAllNaturalNum {
    public static void main(String[] args) {
        System.out.println("Enter Number");
        Scanner s=new Scanner(System.in);
        int n= s.nextInt();
        for(int i=1;i<=n;i++)
        {
            System.out.println(i);
        }

    }
}
