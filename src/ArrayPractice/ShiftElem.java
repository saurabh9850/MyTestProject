package ArrayPractice;

import java.util.Arrays;

public class ShiftElem {
    public static void main(String[] args) {
        int a[]={2,4,6,98,90,76,56};
//        int a[]=new int[5];
//        for(int i=0;i<a.length;i++)
//        {
//            a[i]=i+1;
//        }
        System.out.println(Arrays.toString(a));
//        for(int i=0;i<a.length-1;i++)
//        {
//            int t=a[i];
//            a[i]=a[i+1];
//            a[i+1]=t;
//        }
//        System.out.println(Arrays.toString(a));
        for(int i=0;i<a.length-1;i++)
        {
            for(int j=0;j<a.length-1-i;j++)
            {
                if(a[j]>a[j+1])
                {
                    int t=a[j];
                    a[j+1]=a[j];
                    a[j]=t;
                }
            }

        }
        System.out.println(Arrays.toString(a));
    }

}
