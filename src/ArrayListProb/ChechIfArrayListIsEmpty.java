package ArrayListProb;

import java.util.ArrayList;

public class ChechIfArrayListIsEmpty {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(19);
        list.add(22);
        list.add(3);
        list.add(17);
        list.add(23);
        list.add(31);
        System.out.println(list.isEmpty());
        list.clear();
        System.out.println(list.isEmpty());
    }
}
