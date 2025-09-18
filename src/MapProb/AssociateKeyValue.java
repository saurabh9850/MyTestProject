package MapProb;

import java.util.HashMap;
import java.util.Map;

public class AssociateKeyValue {
    public static void main(String[] args) {
        HashMap<Integer,String> map=new HashMap<>();
        map.put(1,"Saurabh");
        map.put(2,"Chavan");
        map.put(3,"Ajay");
        map.put(4,"Sanjay");
        map.put(5,"Rahul");
        for (Map.Entry x: map.entrySet())
        {
            System.out.println(x.getKey()+" "+x.getValue());
        }

    }
}
