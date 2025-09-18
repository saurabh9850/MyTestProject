package JavaConceptOfTheDayAllStreamProgrames;
import java.util.*;
import java.util.stream.Collectors;

public class MostRepeatedElementInArray {
    public static void main(String[] args) {
        List<String> listOfStrings = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Pen", "Note Book", "Pencil");
        Map<String,Long> map=listOfStrings.stream().collect(Collectors.groupingBy(i->i,Collectors.counting()));
        System.out.println(map);

    }
}
