package InnerClassProgrammes;

public class CreatingThreadByImplimentingRunnable {
    public static void main(String[] args) {
        Runnable r=new Runnable() {
            @Override
            public void run() {
                for(int i=0;i<=5;i++)
                System.out.println("Thread1");

            }
        };
        Thread t=new Thread(r);
        t.start();
        System.out.println("Main Thread");
    }
}
