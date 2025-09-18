package Pattern;

public class Triangle {
    public static void main(String[] args) {
       int end=1;
//        for (int i = 1; i <6 ; i++) {
//            for (int j = 0; j <end ; j++) {
//                System.out.print("*");
//
//            }
//            System.out.println();end++;
//
//        }
// 2nd prob
//        for (int i = 1; i <6 ; i++) {
//            int cnt=0;
//            for (int j = 0; j <end ; j++) {
//                System.out.print((char)(65+cnt));
//                cnt++;
//
//            }
//            System.out.println();end++;
//
//        }
        //3rd prob
          int b=0;
        for (int i = 1; i <6 ; i++) {
            int cnt=0;
            for (int j =0; j <end ; j++) {
                System.out.print((char)(65+cnt+b));
                cnt=cnt+2;

            }
            System.out.println();end++;
            b++;

        }
    }
}
