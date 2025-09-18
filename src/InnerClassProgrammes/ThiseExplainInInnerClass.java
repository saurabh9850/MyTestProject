package InnerClassProgrammes;

public class ThiseExplainInInnerClass {
    int x=10;
    class Inner{
        int x=100;
        public void show(){
            int x=1000;
            System.out.println(x);
            System.out.println(this.x);
            System.out.println(ThiseExplainInInnerClass.this.x);
        }
    }

    public static void main(String[] args) {
        new ThiseExplainInInnerClass().new Inner().show();
    }
}
