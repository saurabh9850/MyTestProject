package InnerClassProgrammes;

import java.util.ArrayList;
import java.util.Scanner;

public class CreatingThreadInMethodsArgument {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Thread1");
            }
        }).start();
        System.out.println("Main Thread");
        ArrayList<Object> list = new ArrayList<>();
    }
}
