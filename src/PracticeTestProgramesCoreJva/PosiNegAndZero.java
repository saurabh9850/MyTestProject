package PracticeTestProgramesCoreJva;

import java.util.Scanner;

public class PosiNegAndZero {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int p=0;int n=0;int z=0;
        while(true)
        {
           int num= s.nextInt();
           if(num==000)
               break;
           if(num>0)
               p++;
           else if(num<0)
               n++;
           else
               z++;

        }
        System.out.println("Positive "+p);
        System.out.println("Negative "+n);
        System.out.println("Zero "+z);
        s.close();

    }
}
