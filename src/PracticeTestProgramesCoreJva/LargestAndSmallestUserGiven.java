package PracticeTestProgramesCoreJva;

import java.util.Scanner;

public class LargestAndSmallestUserGiven {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("To run enter: 1111");
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        while(true)
        {
            int num=s.nextInt();

            if(num==1111) break;
            else if(num>max)
                max=num;
            else if (num<min)
                min=num;

        }
        System.out.println("Max Value: "+max);
        System.out.println("Min value: "+min);
    }
}
