package InnerClassProgrammes;

public class AccFromStaticAreaOfOuterClass {
    class Inner{
        public void show(){
            System.out.println("Inner Class Method Called");
        }
    }

    public static void main(String[] args) {
        new AccFromStaticAreaOfOuterClass().new Inner().show();
    }
}
