package ArrayPractice;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int []a= {4, 5, 9, 4, 9, 8, 2, 2, 1};
        for (int i = 0; i < a.length; i++) {
            int cnt=0;
            for (int j = 0; j <i+1 ; j++) {
                if(a[i]==a[j])
                    cnt++;

            }

        }
    }
}
