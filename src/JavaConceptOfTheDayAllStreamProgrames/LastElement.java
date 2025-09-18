package JavaConceptOfTheDayAllStreamProgrames;
import java.util.*;
import java.util.stream.Collectors;

public class LastElement {
    public static void main(String[] args) {
        List<String> listOfStrings = Arrays.asList("One", "Two", "Three", "Four", "Five", "Six");
        listOfStrings.stream().skip(listOfStrings.size()-1).forEach(i-> System.out.println(i));

    }
}
