package JavaConceptOfTheDayAllStreamProgrames;
import java.util.*;
import java.util.stream.Collectors;

public class FrequcyOfEachWord {
    public static void main(String[] args) {
        List<String> stationeryList = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Stapler", "Note Book", "Pencil");
        Map<String,Long> map=stationeryList.stream().collect(Collectors.groupingBy(i->i,Collectors.counting()));
        System.out.println(map);
    }
}
