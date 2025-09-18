package PracticeTestProgramesCoreJva;

import java.util.Scanner;

public class ReverseTable {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        for (int i=10;i>=1;i--)
        {
            System.out.println(n*i);
        }
    }
}
