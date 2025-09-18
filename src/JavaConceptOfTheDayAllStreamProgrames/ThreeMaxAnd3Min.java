package JavaConceptOfTheDayAllStreamProgrames;
import java.util.*;
public class ThreeMaxAnd3Min {
    public static void main(String[] args) {
        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
        List<Integer> max_three=listOfIntegers.stream().sorted((i,j)->j.compareTo(i)).limit(3).toList();
        System.out.println(max_three);
        List<Integer> min_Three=listOfIntegers.stream().sorted().limit(3).toList();
        System.out.println(min_Three);
    }
}
