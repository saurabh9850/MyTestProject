package InnerClassProgrammes;

public class IfMethodIsInstanceForMLIC {
     int a=10;
     static int b=20;
    public void instaceMethod(){
        class Inner{
            public void show()
            {
                System.out.println(a);
                System.out.println(b);
            }

        }
        Inner i=new Inner();
        i.show();

    }

    public static void main(String[] args) {
        IfMethodIsInstanceForMLIC i=new IfMethodIsInstanceForMLIC();
        i.instaceMethod();
    }
}
