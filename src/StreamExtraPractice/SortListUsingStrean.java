package StreamExtraPractice;
import java.util.*;
public class SortListUsingStrean {
    public static void main(String[] args) {
        List<Integer> myList = Arrays.asList(10,15,8,49,25,98,98,32,15);
        List<Integer> list=myList.stream().sorted().toList();
        System.out.println(list);
    }
}
