package JavaConceptOfTheDayAllStreamProgrames;
import java.util.*;
public class MaxAndMinNumber {
    public static void main(String[] args) {
        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
        int max=listOfIntegers.stream().max((i,j)->i.compareTo(j)).get();
        int min=listOfIntegers.stream().min((i,j)->i.compareTo(j)).get();
        System.out.println("Max "+max);
        System.out.println("Min "+min);

    }
}
