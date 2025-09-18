package ArrayListProb;

import java.util.ArrayList;
import java.util.Iterator;

public class IterateArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(23);
        list.add(5);
        for(int data:list)
        {
            System.out.println(data);
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));

        }

    }
}
