package PracticeTestProgramesCoreJva;

import java.util.Scanner;

public class SumOfNumbersOfDigit {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int num=s.nextInt();
        int sum=0;
        while (num>0)
        {
            int n=num%10;
            sum=sum+n;
            num=num/10;

        }
        System.out.println("Sum= "+sum);

    }
}
