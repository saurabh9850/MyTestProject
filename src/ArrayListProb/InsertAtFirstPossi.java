package ArrayListProb;

import java.util.ArrayList;

public class InsertAtFirstPossi {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println(list);
        list.add(0,8);
        System.out.println(list);
    }
}
