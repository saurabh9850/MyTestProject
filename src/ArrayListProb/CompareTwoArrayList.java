package ArrayListProb;

import java.util.ArrayList;
import java.util.Collections;

public class CompareTwoArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(19);
        list.add(22);
        list.add(3);
        list.add(17);
        list.add(23);
        list.add(31);
        ArrayList<Integer> list1=new ArrayList<>();
        list1.add(19);
        list1.add(22);
        list1.add(3);
        list1.add(17);
        list1.add(23);
        list1.add(31);
        ArrayList<String> list3=new ArrayList<>();
        for (int data:list)
        {
            list3.add(list1.contains(data)? "Yes":"No");

        }
        System.out.println(list3);

    }
}
