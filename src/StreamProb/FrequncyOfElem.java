package StreamProb;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequncyOfElem {
    public static void main(String[] args) {
        String s = "saurabhsdfgsau";
//        s.chars().distinct().mapToObj(i -> (char) i).forEach(ch -> {
//            long count = s.chars().filter(i -> i == ch).count();
//            System.out.println(ch + " " + count)};

            //Or
            char c[] = s.toCharArray();
            List<Character> list = new ArrayList<>();
            for (char data : c) {
                list.add(data);
            }

            Map<Character, Long> map = list.stream().collect(Collectors.groupingBy((i -> i), Collectors.counting()));
            map.forEach((k,v)-> System.out.println(k+" "+v));


        }
    }


