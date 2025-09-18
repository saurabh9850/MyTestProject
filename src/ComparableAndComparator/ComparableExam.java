package ComparableAndComparator;

import java.util.*;

class Students implements Comparable<Students>{
    int id;
    String name;
    int rollNum;

    public Students(int id, String name, int rollNum) {
        this.id = id;
        this.name = name;
        this.rollNum = rollNum;
    }




    @Override
    public String toString() {
        return "Students{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", rollNum=" + rollNum +
                '}';
    }

 
    public int getRollNum() {
        return rollNum;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setRollNum(int rollNum) {
        this.rollNum = rollNum;
    }


    @Override
    public int compareTo(Students o) {
        return this.id-o.id;
    }
}

public class ComparableExam {
    public static void main(String[] args) {
        List<Students> list=new ArrayList<>();
        list.add(new Students(1,"saurabh",23));
        list.add(new Students(7,"saurabh",28));
        list.add(new Students(5,"saurabh",29));
        list.add(new Students(9,"saurabh",22));
        Collections.sort(list);
        System.out.println(list);
    }


}
