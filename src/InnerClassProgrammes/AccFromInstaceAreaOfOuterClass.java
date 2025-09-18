package InnerClassProgrammes;

public class AccFromInstaceAreaOfOuterClass {

    class Inner{
        public void show()
        {
            System.out.println("Inner Class Method Called");
        }
    }
    public void outerMethod(){
         Inner i=new Inner();
         i.show();
    }

    public static void main(String[] args) {
        AccFromInstaceAreaOfOuterClass a=new AccFromInstaceAreaOfOuterClass();
        a.outerMethod();

    }
}
