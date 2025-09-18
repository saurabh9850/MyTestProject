package JavaConceptOfTheDayAllStreamProgrames;

import java.util.stream.IntStream;

public class First10EvenNumber {
    public static void main(String[] args) {
        IntStream.rangeClosed(1,10).map(i->i*2).forEach(j-> System.out.println(j));
    }
}
