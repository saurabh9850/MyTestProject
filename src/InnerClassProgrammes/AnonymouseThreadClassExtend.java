package InnerClassProgrammes;

public class AnonymouseThreadClassExtend {

    public static void main(String[] args) {
       Thread t=new Thread(){
           public void run(){
               for(int i=0;i<5;i++){
                   try {
                       Thread.sleep(3000);
                   } catch (InterruptedException e) {
                       throw new RuntimeException(e);
                   }
                   System.out.println("Thread1");}
            }
        };
       t.start();
        System.out.println("Main Thread");
    }
}
