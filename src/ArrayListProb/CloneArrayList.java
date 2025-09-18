package ArrayListProb;

import java.util.ArrayList;

public class CloneArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(19);
        list.add(22);
        list.add(3);
        list.add(17);
        list.add(23);
        list.add(31);
        ArrayList<Integer> list1=(ArrayList<Integer> )list.clone();
        System.out.println(list1);

    }
}
