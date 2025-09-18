package StreamExtraPractice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


public class CheckIfRepeated {

    public boolean test(List<Integer> list,HashSet<Integer> set){

        if(list.size()==set.size())
        {
            return false;
        }
        else {
            return true;
        }

    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 3, 2, 4, 5};
        CheckIfRepeated c=new CheckIfRepeated();
        List<Integer> list = Arrays.stream(arr).boxed().collect(Collectors.toList());
        HashSet<Integer> set = new HashSet<>(list);
        boolean t= c.test(list,set);

        System.out.println(t);


    }
}
