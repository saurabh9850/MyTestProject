package ArrayListProb;

import java.util.ArrayList;

public class Repace2ndElement {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(19);
        list.add(22);
        list.add(3);
        list.set(1,6);
        System.out.println(list);
    }
}
