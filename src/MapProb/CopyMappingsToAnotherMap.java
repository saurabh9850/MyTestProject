package MapProb;

import java.util.HashMap;

public class CopyMappingsToAnotherMap {
    public static void main(String[] args) {
        HashMap<Integer,String> map=new HashMap<>();
        map.put(1,"Saurabh");
        map.put(2,"Chavan");
        map.put(3,"Ajay");
        map.put(4,"Sanjay");
        map.put(5,"Rahul");
        HashMap<Integer,String> map1=new HashMap<>();
        map1.putAll(map);
        System.out.println(map1.entrySet());
    }
}
