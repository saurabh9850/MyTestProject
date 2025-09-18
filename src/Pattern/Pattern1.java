package Pattern;

public class Pattern1 {
    public static void main(String[] args) {
        int end=5;
        int space=5;
        for (int i = 1; i <=6 ; i++) {
            int cnt=1;
            for (int j = 0; j <end ; j++) {
                if(j<=space)
                {
                    System.out.print("  ");
                }
                else
                {
                    System.out.print(cnt+" ");
                    if(j<5)
                        cnt++;
                    else cnt--;
                }
            }
            System.out.println();
            end++;
            space--;

        }
    }
}

