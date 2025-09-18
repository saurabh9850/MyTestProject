package InnerClassProgrammes;

public class OutSideFromOuterClass {
    class Inner{
        public void display(){
            System.out.println("Inner class Method called display");
        }
    }
}
class OutSide{

    public static void main(String[] args) {
        new OutSideFromOuterClass().new Inner().display();
    }
}
