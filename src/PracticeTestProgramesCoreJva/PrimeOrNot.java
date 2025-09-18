package PracticeTestProgramesCoreJva;

import java.util.Scanner;

public class PrimeOrNot {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int num=s.nextInt(); int cnt=0;
        for(int i=2;i<num/2;i++)
        {
            if(num%i==0)
            {
                cnt++;
            }

        }
        if(cnt>0)
            System.out.println("Not Prime Number");
        else
            System.out.println("Prime number");;
    }

}
