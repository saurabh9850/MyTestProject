package InnerClassProgrammes;

public class MethodLocalInnerClass {
      public void display(){
          class Inner{
              public void add(int a,int b)
              {
                  System.out.println(a+b);
              }

          }
          Inner i=new Inner();
          i.add(10,23);
          i.add(10,2);
          i.add(10,7);



      }

    public static void main(String[] args) {
        new MethodLocalInnerClass().display();
    }
}
