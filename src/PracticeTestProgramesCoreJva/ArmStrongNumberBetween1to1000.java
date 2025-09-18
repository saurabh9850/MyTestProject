package PracticeTestProgramesCoreJva;

public class ArmStrongNumberBetween1to1000 {
    public static void main(String[] args) {
        for(int i=1;i<=1000;i++)
        { int temp=i;
            int num=i;
            int temp2=i;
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
                System.out.println(num);

        }
    }
}
