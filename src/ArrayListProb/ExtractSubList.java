package ArrayListProb;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ExtractSubList {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(19);
        list.add(22);
        list.add(3);
        list.add(17);
        list.add(23);
        list.add(31);
        List<Integer> list1=new ArrayList<>();
        list1=list.subList(0,2);
        System.out.println(list1);

    }
}
