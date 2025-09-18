package JavaConceptOfTheDayAllStreamProgrames;
import java.util.*;
import java.util.stream.Collectors;

public class JoinStringWith {
    public static void main(String[] args) {
        List<String> listOfStrings = Arrays.asList("Facebook", "Twitter", "YouTube", "WhatsApp", "LinkedIn");
        String s=listOfStrings.stream().collect(Collectors.joining(",-"));
        System.out.println(s);
    }
}
