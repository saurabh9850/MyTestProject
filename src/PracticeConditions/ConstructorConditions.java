package PracticeConditions;

public class ConstructorConditions {
    ConstructorConditions(int a){
        System.out.println("Parameter cons called");
    }
    ConstructorConditions(){
        System.out.println("ConstructorConditions called");
    }

}
class B extends ConstructorConditions{

    B(){
        System.out.println("B constructor");
    }
    B(int b){
      
        System.out.println("B constructor Param");
    }

    public static void main(String[] args) {
   B b=new B();
   B c=new B(6);
    }

}
