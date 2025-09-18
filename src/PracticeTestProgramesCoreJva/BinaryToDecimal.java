package PracticeTestProgramesCoreJva;

import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int binary=s.nextInt();
        int decimal=0;
        int power=0;
        for(;binary!=0;binary=binary/10)
        {
            int digit=binary%10;
            decimal=decimal+digit*(int)Math.pow(2,power);
            power++;
        }
        System.out.println(decimal);
    }
}
