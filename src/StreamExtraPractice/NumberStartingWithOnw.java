package StreamExtraPractice;

import java.util.Arrays;
import java.util.List;

public class NumberStartingWithOnw {
    public static void main(String[] args) {
        List<Integer> myList = Arrays.asList(10,15,8,49,25,98,32);
          myList.stream().map(i->i+"").filter(i->i.startsWith("1")).forEach(j-> System.out.println(j+" "));

          //2nd way if array Given
        int[] arr = {10,15,8,49,25,98,32};
        Arrays.stream(arr).boxed().map(i->i+"").filter(i->i.startsWith("1")).forEach(j-> System.out.println(j+" "));

    }
}
