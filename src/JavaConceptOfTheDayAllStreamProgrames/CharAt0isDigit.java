package JavaConceptOfTheDayAllStreamProgrames;

import java.util.Arrays;
import java.util.*;
public class CharAt0isDigit {
    public static void main(String[] args) {

        String str = "ROTATOR";
        List<String> listOfStrings = Arrays.asList("One", "2wo", "3hree", "Four", "5ive", "Six");
        listOfStrings.stream().filter(i->Character.isDigit(i.charAt(0))).forEach(j-> System.out.println(j));
    }
}
