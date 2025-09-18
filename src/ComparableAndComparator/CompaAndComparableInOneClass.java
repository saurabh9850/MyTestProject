package ComparableAndComparator;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student2 implements Comparable<Student2>{
    int id;
    int roll;
    String name;
    Student2(int id,int roll,String name){
        this.id=id;
        this.roll=roll;
        this.name=name;
    }

    @Override
    public String toString() {
        return "Student2{" +
                "id=" + id +
                ", roll=" + roll +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public int compareTo(Student2 o) {
        return this.id-o.id;
    }
}
public class CompaAndComparableInOneClass {
    public static void main(String[] args) {
        List<Student2> list=new ArrayList<>();
        list.add(new Student2(1,23,"Saurabh"));
        list.add(new Student2(7,24,"Ajay"));
        list.add(new Student2(5,21,"Narayan"));
        list.add(new Student2(9,29,"Ram"));
        Collections.sort(list);
        System.out.println(list);
        Collections.sort(list, new Comparator<Student2>() {
            @Override
            public int compare(Student2 o1, Student2 o2) {
                return o1.roll-o2.roll;
            }
        });
        System.out.println(list);


    }
}
