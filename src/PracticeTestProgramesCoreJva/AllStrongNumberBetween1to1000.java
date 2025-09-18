package PracticeTestProgramesCoreJva;

public class AllStrongNumberBetween1to1000 {
    public static void main(String[] args) {
        for(int i=1;i<=1000;i++)
        {  int num=i;
            int temp=num;
            int sum=0;
            while(temp>0)
            {   int fact=1;
                int n=temp%10;
                for(int j=1;j<=n;j++)
                {
                  fact=fact*j;
                }
                sum=sum+fact;
                temp=temp/10;
            }
            if(sum==num)
                System.out.println(num);
        }
    }
}
