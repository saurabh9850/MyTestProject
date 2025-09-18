package StreamExtraPractice;

import java.util.*;
import java.util.stream.Collectors;

public class FindAllEvenNumber {
//1st way
public static void main(String[] args) {
    List<Integer> list = Arrays.asList(10,15,8,49,25,98,32);
    int[] arr = {10,15,8,49,25,98,32};
    List<Integer> evenList=list.stream().filter(i->i%2==0).toList();
    System.out.println(evenList);

    //2nd way
    Map<Boolean,List<Integer>> map=Arrays.stream(arr).boxed().collect(Collectors.partitioningBy(i->i%2==0));
    System.out.println(map);

}
}
