package ArrayListProb;

import java.util.ArrayList;

public class JoinTwoArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(19);
        list.add(22);
        list.add(3);
        list.add(17);
        list.add(23);
        list.add(31);
        ArrayList<Integer> list1=new ArrayList<>();
        list1.add(91);
        list1.add(67);
        list1.add(39);
        list1.add(17);
        list1.add(23);
        list1.add(31);
        ArrayList<Integer> list3=new ArrayList<>();
        list3.addAll(list);
        list3.addAll(list1);
        System.out.println(list3);
    }
}
