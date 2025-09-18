package StreamExtraPractice;
import java.util.*;
public class DuplicateElement {
    public static void main(String[] args) {
        List<Integer> myList = Arrays.asList(10,15,8,49,25,98,98,32,15);
        Set<Integer> set=new HashSet<>(myList);
        List<Integer> list=new ArrayList<>(set);
        System.out.println(list);
        //2nd way
        Set<Integer> set1=new HashSet<>();
        myList.stream().filter(i->(!set1.add(i))).forEach(i-> System.out.println(i));



    }
}
