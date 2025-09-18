package ArrayPractice;

public class Test {

        public void show(String s) {
            System.out.println("String method");
        }

        public void show(Object o) {
            System.out.println("Object method");
        }

        public static void main(String[] args) {
            Test t = new Test();
            t.show(null);
        }
    }

