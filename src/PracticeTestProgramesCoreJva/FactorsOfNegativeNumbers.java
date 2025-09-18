package PracticeTestProgramesCoreJva;

import java.util.Scanner;

public class FactorsOfNegativeNumbers {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int newNum=Math.abs(n);
        for(int i=1;i<=newNum;i++)
        {
            if(newNum%i==0)
                System.out.println(i+" "+(-i));
        }
    }
}
