package JavaConceptOfTheDayAllStreamProgrames;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequncyOfEachElement {
    public static void main(String[] args) {
        String inputString = "Java Concept Of The Day";

        Map<Character,Long> list=inputString.chars().mapToObj(i->(char)i).collect(Collectors.groupingBy(i->i,Collectors.counting()));
        System.out.println(list);

    }
}
