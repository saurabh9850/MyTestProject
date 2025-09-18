package PracticeTestProgramesCoreJva;

import java.util.Scanner;

public class HCFOfTwoNumber {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int b=s.nextInt();
        if(a>b)
        {
            while(b>0)
            {
                int t=b;
                b=b%10;
                a=t;
            }

            System.out.println(a);
        }
      if(b>0)
      {
          while (a>0)
          {
              int t=a;
              a=a%10;
              b=t;
          }
          System.out.println(b);
      }


    }

}
