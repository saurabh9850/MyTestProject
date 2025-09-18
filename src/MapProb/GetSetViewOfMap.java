package MapProb;

import java.util.HashMap;
import java.util.Set;

public class GetSetViewOfMap {
    public static void main(String[] args) {
        HashMap<Integer,String> map=new HashMap<>();
        map.put(1,"Saurabh");
        map.put(2,"Chavan");
        map.put(3,"Ajay");
        map.put(4,"Sanjay");
        map.put(5,"Rahul");
        Set set=map.entrySet();
        System.out.println(set);
    }
}
