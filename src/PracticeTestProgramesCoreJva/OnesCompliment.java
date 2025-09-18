package PracticeTestProgramesCoreJva;

import java.util.Scanner;

public class OnesCompliment {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        String s1=s.nextLine();
        String s2="";
        for(int i=0;i<s1.length();i++)
        {
          if(s1.charAt(i)=='1')
          {
              s2=s2+'0';
          }
         else if(s1.charAt(i)=='0')
          {
              s2=s2+'1';
          }
        }
        System.out.println(s2);
    }


}
