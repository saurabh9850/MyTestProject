package InnerClassProgrammes;

public class NormalInnerClass {
    class Inner {
        public void show()

        {
            System.out.println("Inner Class Method Called");
        }
    }        public static void main(String[] args) {
            new NormalInnerClass().new Inner().show();
        }
    }

