package StreamProb;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class IfLengthmoreThan5 {
    public static void main(String[] args) {
       List<Integer> list= IntStream.of(new int []{1,2,3,4,5,6,7,8,9}).filter(i->i>5).distinct().boxed().toList();
        System.out.println(list);

    }
}
