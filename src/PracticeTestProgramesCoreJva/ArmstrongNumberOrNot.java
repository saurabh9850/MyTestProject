package PracticeTestProgramesCoreJva;

import java.util.Scanner;

public class ArmstrongNumberOrNot {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int num=s.nextInt();
        int temp=num;
        int temp2=num;
        int cnt=0;
        while(temp>0)
        {
            temp=temp/10;
            cnt++;
        }
        double sum=0;
       while(temp2>0)
       {
           int a=temp2%10;
           sum=sum+Math.pow(a,cnt);
           temp2=temp2/10;
       }
       if(sum==num)
           System.out.println("ArmStrong Number");
       else
           System.out.println("Not ArmStrong Number");
    }
}
