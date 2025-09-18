package Pattern;

public class Pattern123 {
    public static void main(String[] args) {
        int end=6;
        for (int i = 0; i <11 ; i++) {
            int cnt=1;
            for (int j = 0; j < end; j++) {
                System.out.print(cnt+" ");
                cnt++;
            }
            System.out.println();
            if(i<=4)
            {
                end--;
            }
            else
                end++;
        }

   }
//            1 2 3 4 5 6
//            1 2 3 4 5
//            1 2 3 4
//            1 2 3
//            1 2
//            1
//            1 2
//            1 2 3
//            1 2 3 4
//            1 2 3 4 5
//            1 2 3 4 5 6

}
