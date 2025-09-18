package JavaConceptOfTheDayAllStreamProgrames;
import java.util.*;
public class SortInIncreasingOrderLength {
    public static void main(String[] args) {
        List<String> listOfStrings = Arrays.asList("Java", "Python", "C#", "HTML", "Kotlin", "C++", "COBOL", "C");
        List<String> list=listOfStrings.stream().sorted(Comparator.comparing(String::length)).toList();
        System.out.println(list);
        //Or
        List<String> list1=listOfStrings.stream().sorted((i,j)->Integer.compare(i.length(),j.length())).toList();
        System.out.println(list1);

    }
}
