package ArrayPractice;

public class FirstRepatatingNumber {
    public static void main(String[] args) {
        int a[]= {5, 3, 4, 3, 5, 6};
        int cnt=0;
        for (int i = 0; i <a.length ; i++) {
            for (int j = 0; j <a.length ; j++) {
                if(a[i]==a[j])
                {
                    cnt++;
                }

            }
            if(cnt>=2)
            {
                System.out.println(a[i]);
                break;
            }

        }

    }
}
