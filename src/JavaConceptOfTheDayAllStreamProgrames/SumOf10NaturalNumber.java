package JavaConceptOfTheDayAllStreamProgrames;

import java.util.stream.IntStream;

public class SumOf10NaturalNumber {
    public static void main(String[] args) {
        int sum= IntStream.rangeClosed(1,11).sum();
        System.out.println(sum);
    }
}
