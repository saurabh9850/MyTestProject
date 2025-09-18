package ArrayPractice;

import java.util.Arrays;

public class EvenSortOnly {
    public static void main(String[] args) {
        int a[]= {5, 2, 9, 8, 1, 4};
        int cnt=0;
        for (int i=0;i<a.length;i++)
        {
            if(a[i]%2==0)
            {
                cnt++;
            }
        }
        int b[]=new int[cnt];
        int index=0;
        for (int i=0;i<a.length;i++)
        {
            if(a[i]%2==0)
            {  b[index++]=a[i];
            }
        }
        for(int i=0;i<b.length;i++)
        {
            for(int j=0;j<b.length-1-i;j++)
            {
                if(b[j]>b[j+1])
                {
                    int t=b[j];
                    b[j]=b[j+1];
                    b[j+1]=t;
                }
            }
        }
        int ind=0;
        for(int i=0;i<a.length;i++)
        {
            if(a[i]%2==0)
            {
                a[i]=b[ind++];
            }
        }
        System.out.println(Arrays.toString(a));


    }
}
