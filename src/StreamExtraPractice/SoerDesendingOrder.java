package StreamExtraPractice;
import java.util.*;
import java.util.stream.Collectors;

public class SoerDesendingOrder {
    public static void main(String[] args) {
        List<Integer> myList = Arrays.asList(10,15,8,49,25,98,98,32,15);
        List<Integer> list=myList.stream().sorted((i,j)->j.compareTo(i)).toList();
        System.out.println(list);
        //or
        myList.stream().sorted(Collections.reverseOrder()).forEach(System.out::println);
    }
}
