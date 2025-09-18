package JavaConceptOfTheDayAllStreamProgrames;
import java.util.*;
public class FindSecondLargestInArray {
    public static void main(String[] args) {
        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
        int num=listOfIntegers.stream().sorted((i,j)->j.compareTo(i)).skip(1).findFirst().get();
        System.out.println(num);

    }
}
