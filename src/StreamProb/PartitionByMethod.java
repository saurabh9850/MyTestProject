package StreamProb;
import java.util.*;
import java.util.stream.Collectors;

public class PartitionByMethod {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35, 40);
        Map<Boolean,List<Integer>> list=numbers.stream().collect(Collectors.partitioningBy(n->n%2==0));
        System.out.println(list);

    }
}
