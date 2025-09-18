package JavaConceptOfTheDayAllStreamProgrames;

import java.util.stream.IntStream;

public class FindSumOfAllDigitInNumber {
    public static void main(String[] args) {
        int i = 15623;
        int sum=String.valueOf(i).chars().map(j->j-'0').sum();
        System.out.println(sum);
    }
}
