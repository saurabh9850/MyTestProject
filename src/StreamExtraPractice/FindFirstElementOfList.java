package StreamExtraPractice;

import java.util.Arrays;
import java.util.List;

public class FindFirstElementOfList {
    public static void main(String[] args) {
        List<Integer> myList = Arrays.asList(10,15,8,49,25,98,98,32,15);
        int first_element=myList.stream().findFirst().get();
        System.out.println(first_element);
        int[] arr = {10,15,8,49,25,98,98,32,15};
        Arrays.stream(arr).boxed().findFirst().ifPresent(System.out::print);


    }
}
