package PracticeTestProgramesCoreJva;

import java.util.Scanner;

public class PrimeFactor {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int num=s.nextInt();
        for(int i=2;i<num/2;i++)
        {
            while(num%i==0)
            {
                System.out.println(i+" ");
                num=num/i;
            }
        }

    }
}
