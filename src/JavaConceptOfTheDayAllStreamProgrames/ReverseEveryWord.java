package JavaConceptOfTheDayAllStreamProgrames;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseEveryWord {
    public static void main(String[] args) {
        String str = "Java Concept Of The Day";
        String s= Arrays.stream(str.split(" ")).map(i->new StringBuffer(i).reverse()).collect(Collectors.joining(" "));
        System.out.println(s);
    }
}
