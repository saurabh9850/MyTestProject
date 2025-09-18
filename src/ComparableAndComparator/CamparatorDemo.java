package ComparableAndComparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Studentss {
    int id;
    String name;
    Studentss(int id,String name){
        this.id=id;
        this.name=name;
    }



    @Override
    public String toString() {
        return "Studentss{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }


}
public class CamparatorDemo {
    public static void main(String[] args) {
        List<Studentss> list=new ArrayList<>();
        list.add(new Studentss(1,"Saurabh"));
        list.add(new Studentss(9,"vijay"));
        list.add(new Studentss(5,"niraj"));

        Collections.sort(list, new Comparator<Studentss>() {
            @Override
            public int compare(Studentss o1, Studentss o2) {
                return o1.id- o2.id;
            }
        });
        System.out.println(list);


    }
}
