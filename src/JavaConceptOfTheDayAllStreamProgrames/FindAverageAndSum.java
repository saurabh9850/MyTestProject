package JavaConceptOfTheDayAllStreamProgrames;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindAverageAndSum {
    public static void main(String[] args) {
        int[] a = new int[] {45, 12, 56, 15, 24, 75, 31, 89};
        IntSummaryStatistics s =Arrays.stream(a).summaryStatistics();
        System.out.println(s.getSum());;
        System.out.println(s.getAverage());

    }
}
