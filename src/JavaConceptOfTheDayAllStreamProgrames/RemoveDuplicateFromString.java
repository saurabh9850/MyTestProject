package JavaConceptOfTheDayAllStreamProgrames;

import java.util.Arrays;
import java.util.*;

public class RemoveDuplicateFromString {
    public static void main(String[] args) {
        List<String> listOfStrings = Arrays.asList("Java", "Python", "C#", "Java", "Kotlin", "Python");
        List<String> list=listOfStrings.stream().distinct().toList();
        System.out.println(list);


    }
}
